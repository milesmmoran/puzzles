// https://www.codewars.com/kata/525f50e3b73515a6db000b83/solutions/scala

def createPhoneNumber(numbers: Seq[Int]): String = {

  val arr = numbers.foldLeft((0, (List[Int](), List[Int](), List[Int]()))) { (acc, i) =>
    val (counter, parts) = acc
    val (p1, p2, p3)     = parts;
    acc._1 match {
      case counter if 0 to 2 contains counter => (counter + 1, (i :: p1, p2, p3));
      case counter if 3 to 5 contains counter => (counter + 1, (p1, i :: p2, p3));
      case counter                            => (counter + 1, (p1, p2, i :: p3));
    }
  }
  val parts = arr._2
  s"(${parts._1.reverse.mkString("")}) ${parts._2.reverse.mkString("")}-${parts._3.reverse.mkString("")}"
}

println(createPhoneNumber(List(3, 1, 4, 5, 6, 7, 8, 9, 10)))

// def createPhoneNumber(numbers: Seq[Int]) = {
//   "(%d%d%d) %d%d%d-%d%d%d%d".format(numbers:_*)
// }

// def createPhoneNumber(numbers: Seq[Int]) = {
//    s"(${numbers.take(3).mkString}) ${numbers.slice(3,6).mkString}-${numbers.drop(6).mkString}"
//  }
