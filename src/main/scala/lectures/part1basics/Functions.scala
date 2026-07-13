package lectures.part1basics

object Functions extends App {

  def aFunction(a: String, b: Int): String = {
    a + " " + b
  }

  println(aFunction("hello", 3))

  def f234() = 42
  println(f234())
  println(f234)

  def aRepeatedF(aString: String, n: Int): String = {
    if (n==1) aString
    else aString + aRepeatedF(aString, n-1)
  }

  println(aRepeatedF("12", 3))

  def aGreetingfunction(name: String, age: Int): String = {
    "Hi, my name is " + name + " and I am " + age + " years old"
  }

  println(aGreetingfunction("John", 21))

  def Factorial(n: Int): Int = {
    if (n <= 0) 1
    else n * Factorial(n-1)
  }

  println("Faktorijal od 4: " + Factorial(4))

  def Fibonaci(n: Int) : Int = {
    if (n == 1 || n == 2) 1
    else Fibonaci(n - 1) + Fibonaci(n - 2)
  }
  println(Fibonaci(6))

  def isPrime(n: Int): Boolean = {
    def isPrimeUntil(t: Int): Boolean = {
      if (t <= 1) true
      else n % t != 0 && isPrimeUntil(t-1)
    }

    isPrimeUntil(n/2)
  }

  println(isPrime(37))
}
