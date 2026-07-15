package lectures.part2oop

import org.w3c.dom.css.Counter

object OOBasics extends  App {

  val person = new Person("John", 26)
  println(person.age)
  println(person.x)
  person.greet("Daniel")

  val counter = new Counter
  counter.increment().increment().increment()
}

class Person(val name: String, val age: Int = 0) {
  val x = 2

  println(1 + 3)

  def greet(name: String): Unit = println(s"${this.name} says: Hi, $name")

  def greet(): Unit = println(s"Hi, I am $name")

  //multiple constructors
  def this(name: String) = this(name, 0)
}

class Writer(val firstName: String, val surname: String, val year: Int) {
  def fullname():String = firstName + " " + surname
}

class Novel(val name: String, val yearOfRealese: Int, val author: Writer) {

  def authorAge(): Int = yearOfRealese - this.author.year

  def isWrittenBy(author: Writer): Boolean =
    if (this.author.firstName != author.firstName || this.author.surname != author.surname || this.author.year  != authorAge()) false
    else true

  def copy(newYearOfRealese: Int): Novel = new Novel(this.name, newYearOfRealese, this.author)

}
class Counter(val count: Int = 0) {
  def currentCount(): Int = this.count


  def increment(): Counter = {
    println("Incrementing...")
    new Counter(this.count + 1)
  }
  def decrement(): Counter = new Counter(this.count - 1)

  def increment(amount: Int): Counter = {
    if (amount <= 0) this
    else increment().increment(amount-1)
  }
  def decrement(amount: Int): Counter = new Counter(this.count - amount)
}