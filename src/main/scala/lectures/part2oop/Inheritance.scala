package lectures.part2oop

object Inheritance extends App {

  class Animal {
    val creatureType = "wild"
    def eat = println("nomnom")
  }

  class Cat extends Animal {
    def crunch(): Unit = {
      eat
      println("crunchcrunch")
    }
  }

  val cat = new Cat

  cat.crunch()

  class Person(name: String, age: Int) {
    def this(name: String) = this(name, 0)
  }
  class Adult(name: String, age: Int, idCard: String) extends Person(name, age)

  class Dog(override val creatureType: String) extends Animal {
//    override val creatureType = "domestic"
    override def eat = {
      super.eat
      println("crunch, crunch")
    }
  }

  val dog = new Dog("k9")
  dog.eat
  println(dog.creatureType)

  //polimorfizam
  val unknownAnimal: Animal = new Dog("k9")
  unknownAnimal.eat
}
