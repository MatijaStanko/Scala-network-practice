package lectures.part1basics

object Recursion extends App {

  def concatenate(aString: String, n: Int): String = {
    def concHelper(n: Int, acc: String): String = {
      if (n <= 1) acc
      else concHelper(n - 1, aString + acc)
    }
    concHelper(n, "")
  }

  def isPrime(n: Int): Boolean = {
    def isPrimeHelper(t: Int, acc: Boolean): Boolean = {
      if (acc == false) false
      else if (t <= 1) true
      else isPrimeHelper(t - 1, n % t != 0 && acc)
    }

    isPrimeHelper(n / 2, true)
  }

  println(isPrime(38))

  def FibonaciTailRec(n: Int): Int = {
    def FibonaciHelper(t: Int, last: Int, nextToLast: Int): Int = {
      if (t >= n) last
      else FibonaciHelper(t + 1, last + nextToLast, last)
    }

    if (n <= 2) 1
    else FibonaciHelper(2, 1, 1)
  }

  println(FibonaciTailRec(10))
}
