package pcf
///
import ast.Term
import evaluator.Evaluator
import evaluator.Evaluator.eval
import gen.Generator
import parser.AbstractParser
import parser.AbstractParser.analyze
import typer.{Type, Typer}
import vm.{Code, VM}

import java.io.{FileInputStream, InputStream}

object PCF:
  def main(args: Array[String]): Unit =
    val (in, filename) =
      if args.length == 0 || args(0).charAt(0) == '-'
      then (System.in, None)
      else (new FileInputStream(args(0)), Some(args(0)))
    val verbose = args.length == 0 || args.length > 1 && args(1) == "-v"
    if (args.contains("-i")) println(s"==> ${interpret(verbose, in)}")
    else
      compile(verbose, in, filename)

  def analyze(verbose: Boolean, in: InputStream): (Term, Type) =
    val term = AbstractParser.analyze(verbose, in)
    (term, Typer.eval(term, Map()))

  def interpret(verbose: Boolean, in: InputStream): String =
    val (term, a) = analyze(verbose, in)
    val value = Evaluator.eval(term, Map())
    s"$value:$a"

  def compile(verbose: Boolean, in: InputStream, filename: Option[String]): Unit =
    val (term, _) = analyze(verbose, in)
    val code = Generator.gen(term)
    if verbose then println(s"Code: $code")
    if !check(verbose: Boolean, term, code) then throw Exception("Implementation Error")

    def check(verbose: Boolean, term: Term, code: Code): Boolean =
      val value = Evaluator.eval(term, Map())
      if verbose then println(s"==> $value")
      val value2 = VM.execute(code)
      if verbose then println(s"VM> $value2")
      value2.toString == value.toString // valid only for integer results
/*
val in: InputStream =
  if args.isEmpty then
    System.in
  else
    FileInputStream(args(0))

//On n'appelle pas Typer.eval pour l'instant car il ne traite pas les cas Fun, App et Fix
val term = analyze(in)
println(s"==> ${eval(term, Map())}")
*/
