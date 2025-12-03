// MathActor.scala

import org.apache.pekko.actor.{Actor, Props}

class MathActor extends Actor {
  override def receive: Receive = {
    case Add(a, b) =>
      sender() ! MathResult(a + b)

    case Subtract(a, b) =>
      sender() ! MathResult(a - b)

    case Multiply(a, b) =>
      sender() ! MathResult(a * b)

    case Divide(a, b) =>
      if (b == 0) sender() ! MathResult(0)
      else sender() ! MathResult(a / b)
  }
}

object MathActor {
  def props(): Props = Props(new MathActor)
}
