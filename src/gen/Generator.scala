package gen

import ast.Term
import vm.Code
import vm.Ins.*
import Term.*
import ast.Op

object Generator :
  def gen(term: Term): Code = term match
    case Number(n) => List(Ldi(n))

    case IfZero(t, e1, e2) =>
      gen(t) ::: List(Test(gen(e1), gen(e2)))

    case BinaryExpression(op, e1, e2) =>
      val operations = op match
        case Op.Plus     => Add
        case Op.Minus    => Sub
        case Op.Multiply => Mul
        case Op.Divide   => Div
        gen(e1) ::: List(Push) ::: gen(e2) ::: List(operations)
