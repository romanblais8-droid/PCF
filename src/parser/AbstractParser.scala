package parser

import ast.Term

import java.io.InputStream

object AbstractParser :
  def analyze(verbose : Boolean, in: InputStream): Term =
    val concreteTree = ConcreteParser.analyze(in)
    val visitor = new ASTVisitor
    val exp = visitor.visit(concreteTree).asInstanceOf[Term]
    if verbose then println(s"AST: $exp")
    exp
