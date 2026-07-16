package lectures.part4pm

import scala.util.Random


object PatternMatching extends App {

  // switch on steroids
  val random = new Random
  val x = random.nextInt(10)

  val descriptiron = x match {
    case 1 => "the One"
    case 2 => "double or nothing"
    case 3 => "three"
    case _ => "something else" // _ = WILDCARD
  }

  println(x)
  println(descriptiron)

  // 1. Decompose values
  case class Person(naem : String, age: Int)
  val bob = Person("Bob", 20)

  val greeting = bob match {
    case Person(n, a) if a < 21=> s"Hi, my name is $n and I can't drink in US"
    case Person(n, a) => s"Hi, my name is $n and I am $a years old"
    case _ => "I dont know who I am"
  }

  println(greeting)


  /*
    1. cases are matched in order
    2. if no cases matched => MatchError
    3. Type of PM - unified of all returning types in all the cases
  * */

  // PM on sealed hierarchies
  sealed class Animal
  case class Dog(breed: String) extends Animal
  case class Parrot(greeting: String) extends Animal

  val animal: Animal = Dog("Terra Nova")
  animal match {
    case Dog(someBread) => println(s"Matched a dog of the $someBread breed")
  }

  // matches everything
  val isEven = x match {
    case n if n % 2 == 0 => true
    case _ => false
  }

  val isEvenCond = if(x % 2 == 0) true else false
  val isEvenNormal = x % 2 == 0

  // Exercices

  trait Expr
  case class Number(n: Int) extends Expr
  case class Sum(e1: Expr, e2: Expr) extends Expr
  case class Prod(e1: Expr, e2:Expr) extends Expr


  def show(e: Expr): String = e match {
    case Number(n) => s"$n"
    case Sum(e1, e2) => show(e1) + " + " + show(e2)
    case Prod(e1,e2) => {
      def maybeShowParentheses(exp: Expr) = exp match {
        case Prod(_, _) => show(exp)
        case Number(_) => show(exp)
        case _ => "(" + show(exp) + ")"
      }

      maybeShowParentheses(e1) + " * " + maybeShowParentheses(e2)
    }
  }

  println(show(Sum(Number(2), Number(3))))
  println(show(Prod(Sum(Number(1), Number(2)), Number(3))))
  println(show(Sum(Prod(Number(2), Number(1)), Number(3))))
}
