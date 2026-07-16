package lectures.part3fp

object TuplesMaps extends App {

  val aTuple = Tuple2(2, "hello, scala")
  println(aTuple)

  println(aTuple._1, aTuple._2)
  println(aTuple.copy(_2 = "goodbye"))
  println(aTuple.swap)

  val aMap: Map[String, Int] = Map()

  val phoneBook = Map(("Jim", 555), "Daniel" -> 789, "JIM" -> 555).withDefaultValue(-1)
  println(phoneBook)

  println(phoneBook.contains("Jim"))
  println(phoneBook("Jim"))
  println(phoneBook("mary"))
  println(phoneBook)

  val newPairing = "Marry" -> "678"
  val newPhoneBook = phoneBook + newPairing
  println(newPhoneBook)

  //functionals

  println(phoneBook.map(pair => pair._1.toLowerCase() -> pair._2))
  println(phoneBook.view.filterKeys(_.startsWith("J")).mkString(" "))
  println(phoneBook.view.mapValues(number => 10 * number).mkString(", "))

  println(phoneBook.toList)
  println(List(("Daniel", 555)).toMap)

  val names = List("Bob", "James", "Angela", "Mery", "Daniel", "Jim")
  println(names.groupBy(name => name.charAt(0)))

  def add(network: Map[String, Set[String]], person: String): Map[String, Set[String]] =
    network + (person -> Set())

  def friend(network: Map[String, Set[String]], a: String, b: String): Map[String, Set[String]] = {
    val friendsA = network(a)
    val friendsB = network(b)

    network + (a -> (friendsA + b)) + (b -> (friendsB + a))
  }

  def unfriend(network: Map[String, Set[String]], a: String, b: String): Map[String, Set[String]] = {
    val friendsA = network(a)
    val friendsB = network(b)

    network + (a -> (friendsA - b)) + (b -> (friendsB - a))
  }

  def noOfFriends(network: Map[String, Set[String]], person: String): Int =
    if (network(person).isEmpty) 0
    else network(person).size



}
