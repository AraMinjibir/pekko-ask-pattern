// MathProtocol.scala

sealed trait MathCommand
case class Add(a: Int, b: Int) extends MathCommand
case class Subtract(a: Int, b: Int) extends MathCommand
case class Multiply(a: Int, b: Int) extends MathCommand
case class Divide(a: Int, b: Int) extends MathCommand

// Response
case class MathResult(result: Int)
