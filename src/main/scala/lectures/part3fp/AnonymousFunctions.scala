package lectures.part3fp

object AnonymousFunctions extends App {

  val doubler: Int => Int = x => x * 2

  val adder: (Int, Int) => Int = (a: Int, b: Int) => a + b

  val justDoSom: () => 3 = () => 3

  println(justDoSom)
  println(justDoSom())

  val stringToint = { (str:String) =>
    str.toInt
  }

  val niceIncrementer: Int => Int = _ + 1 // x => x + 1
  val niceAdder: (Int, Int) => Int = _ + _  // (a: Int, b: Int) => a + b

  val superAdd = (x: Int) => (y: Int) => x + y

  println(superAdd(5)(4))
}
