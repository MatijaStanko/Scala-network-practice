package lectures.part4pm

import exercices.{Cons, MyList, Empty}

object AllThePatterns extends App {

//  // 1- constants
//  val x: Any = "Scala"
//  val constants = x match {
//    case 1 => "a number"
//    case "Scala" => "The Scala"
//    case true => "the Truth"
//    case AllThePatterns => "a singleton object"
//  }
//
//  // 2. match anything
////  2.1 wildcard
//
//  val matchAnything = x match {
//    case _ => ""
//  }
//
////  2.2 variable
//  val matchAVariable = x match {
//    case something => s"I've found $something"
//  }
//
////  3.Tuples
//  val aTuple = (1,2)
//  val matchATuple = aTuple match {
//    case (1,1) =>
//    case (something, 2) => something + 2
//
//  }
//
//  val nestedTuple = (1, (2,3))
//  val matchNested = nestedTuple match {
//    case (_, (2, v)) =>
//  }
//
////  4. casa classes - constructor pattern
//  val aList: MyList[Int] = Cons(1, Cons(2, Empty))
//  val matchAList = aList match {
//    case Empty => ""
//    case Cons(_, Cons(2, Empty)) => ""
//    case Cons(h, t) => ""
//  }
//
////  5 List patterns
//
//  val aStandardList = List(1,2,3,42)
//  val standradLitMatching = aStandardList match {
//    case List(1, _, _, _) => ""
//    case List(1, _*) => ""
//    case 1 :: List(_) => ""
//    case List(1,2,3) :+ 42 => ""
//  }
//
////  6. type specifiers
//  val unkonwn: Any = 2
//  val unkonwnMatch = unkonwn match {
//    case list: List[Int] => ""
//    case _ =>
//  }
//
////  7. name binding
//  val nameBindingMatch = aList match {
//    case nonEmptyList@Cons(_, _) => ""
//    case Cons(1, rest@Cons(h, t)) => ""
//  }
////    8. multipatterns
//
//    val multiPattern = aList match {
//      case Empty | Cons(0, _) => "ili"
//
//    }
//
////    9. if guards
//    val secondElementSpecial = aList match {
//      case Cons(_, Cons(specialElement, _)) if specialElement % 2 == 0 =>
//    }


}


