# pekko-ask-pattern
This project demonstrates a minimal but production-ready Apache Pekko (Akka) Actor system implemented in Scala. It showcases how to build actors that perform computation and return results using the ask pattern, allowing asynchronous request–response interactions via Future.

The implementation includes:

A strongly typed message protocol for math operations

A MathActor responsible for addition, subtraction, multiplication, and division

An ActorSystem wired to execute requests using the ask pattern

A complete example showing how to send commands and handle Future results

This project is intended as a foundational building block for learning distributed systems,
microservices, and actor-model patterns using Pekko, Scala, and Play Framework. 
Key Features

Pure Apache Pekko Actor implementation

Clean separation of message protocol and actor behavior

Asynchronous result handling using ask and Future

Fully functional example application

Easy to extend for real microservices (Pekko Typed, Sharding, Persistence, Kafka integration, etc.)

Technologies

Scala

Apache Pekko (classic actors)

SBT build tool

How It Works

The MathActor receives a math command (add, subtract, multiply, divide).

The message is processed synchronously inside the actor.

A MathResult message is sent back to the sender.

The caller uses ask (?) to obtain the response as a Future.

The result can be logged, composed, or returned via an HTTP API.

This pattern is the basis of scalable message-driven systems and is commonly used to build distributed, fault-tolerant applications.