package lectures.part2oop

class Generics extends App {

  class MyList[+A] {

    def add[B >: A](element: B): MyList[B] = ???

  }

  class MyMap[Key, Value] {

  }
  val listOfIntegers = new MyList[Int]
  val listOfStrings = new MyList[String]

  object MyList {
    def empty[A] : MyList[A] = ???
  }
  val emptyListOfintegers = MyList.empty[Int]

  class Animal

  class Cat extends Animal

  class Dog extends Animal

  class CovariantList[+A]
  val animal : Animal = new Cat
  val animalList: CovariantList[Animal] = new CovariantList[Cat]

  class InvariantList[A]
  val invariantAnimalList: InvariantList[Animal] = new InvariantList[Animal]

  class Trainer[-A]
  val contravariantList: Trainer[Cat] = new Trainer[Animal]

  //bounded types

  class Cage[A <: Animal](animal: A)
  val cage = new Cage[Dog](new Dog)
}
