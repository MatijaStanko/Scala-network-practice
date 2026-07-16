package lectures.part3fp

object Sequences extends App {

  val aSeq = Seq(1,3,2,4)
  println(aSeq)
  println(aSeq.reverse)
  println(aSeq(2))
  println(aSeq ++ Seq(5,6,7))
  println(aSeq.sorted)

  val aRange: Seq[Int] = 1 until  10
  aRange.foreach(println)

//  (1 to 10).foreach(x => println("Hello"))

   val aList = List(1,2,3)
  val prepanded = 42 +: aList :+ 89
  println(prepanded)

  val apples5 = List.fill(5)("apple")
  println(apples5)

  println(aList.mkString("-|-"))

  //arrays
  val numbers = Array(1,2,3,4)
  val threeElements = Array.ofDim[Int](3)

  threeElements.foreach(println)

  numbers(2) = 0
  println(numbers.mkString(" "))

  val numbersSeq: Seq[Int] = numbers
  println(numbersSeq)

  val vector: Vector[Int] = Vector(1,2,3)
  println(vector)

}
