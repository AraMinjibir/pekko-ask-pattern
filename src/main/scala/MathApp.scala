import org.apache.pekko.actor.ActorSystem
import org.apache.pekko.util.Timeout
import org.apache.pekko.actor.typed.scaladsl.adapter._
import math._

import scala.concurrent.duration._
import scala.concurrent.ExecutionContext
import org.apache.pekko.pattern.ask

object MathApp extends App {
  implicit val system: ActorSystem = ActorSystem("MathSystem")
  implicit val ec: ExecutionContext = system.dispatcher

  implicit val timeout: Timeout = Timeout(3.seconds)

  val mathActor = system.actorOf(MathActor.props(), "mathActor")

  // Example usage of ask pattern
  val futureResult = (mathActor ? Add(10, 20)).mapTo[MathResult]

  futureResult.onComplete { res =>
    println(s"Math result = $res")
    system.terminate()
  }
}
