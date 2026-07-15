package lectures.part2oop

object MethodNotations extends App {

  class Person(val name: String, favouriteMovie: String, val age: Int = 0) {
    def likes(movie: String): Boolean = movie == favouriteMovie
    def learns(text: String): String = s"$name learns $text"
    def learnScala: String = learns("Scala")
    def +(person: Person): String = s"${this.name} is hanging out with ${person.name}"
    def +(newName: String): Person = new Person(name + " " + newName, favouriteMovie)
    def unary_! : String = s"$name, what the heck?!"
    def unary_+ : Person = new Person(name, favouriteMovie, age + 1)
    def isAlive: Boolean = true
    def apply(): String =  s"Hi, my name is $name and I like $favouriteMovie"
    def apply(n: Int): String = s"$name watched $favouriteMovie $n times"
  }

  val mary = new Person("Mary", "Inception")
  println(mary.likes("Inception"))
  println(mary likes "Inception")

  val tom = new Person("Tom", "fight Club")
  println(mary + tom)

  println(!mary)

  println(mary likes "Inception")
  println(mary.isAlive)

  println(mary.apply())
  println(mary())

  println((mary + "the Rockstar")())

  println((+mary).age)

  println(mary.learnScala)

  println(mary(2))
}
