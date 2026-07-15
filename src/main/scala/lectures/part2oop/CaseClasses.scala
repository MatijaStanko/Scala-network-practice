package lectures.part2oop

object CaseClasses extends App {

  case class Person(name: String, age: Int)

  val jim = new Person("Jim", 26)
  println(jim.name)

  println(jim)

  val jim2 = new Person("Jim", 26)

  println(jim == jim2)

  val jim3 = jim.copy(age = 45)
  println(jim3)

  // Companion objects
  val thePerson = Person
  val mary = Person(name = "Mary", age = 33)
  println(mary)


}
