def fib (n: Int) = {
  @annotation.tailrec
  def go (i: Int, acc: (Int, Int)): Int= {
    val newVal = acc._1 + acc._2
    i match {
      case _ if i == n => newVal
      case _ => go(i+1, (acc._2, newVal)) }
  }
  val acc = (0,1)
  n match {
    case 0 => acc._1
    case 1 => acc._2
    case _ => go(2, acc)
  }
}

println(fib(4))
