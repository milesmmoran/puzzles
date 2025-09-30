import scala.collection.mutable.ListBuffer

def justify(text: String, width: Int): String = {
  val split        = text.split(" ")
  val (strs, _, _) = split.foldLeft((List.empty[String], List.empty[String], 0)) { (acc, word) =>
    val (strs, cur, i) = acc

    val newL = cur.length match {
      case 0 => cur.length + word.length
      case _ => cur.length + word.length + 1
    }

    val c  = cur.reverse.mkString(" ")
    val cc = (word :: cur).reverse.mkString(" ")

    val newLineNeeded = newL > width
    val isLastLine    = split.length - 1 == i

    (newLineNeeded, isLastLine) match {
      // good
      case (true, true) => (word :: c :: strs, Nil, i + 1)
      // good
      case (true, false) => (c :: strs, List(word), i + 1)
      // good
      case (false, true) => (cc :: strs, Nil, i + 1)
      //
      case (false, false) => (strs, word :: cur, i + 1)
    }
  }
  strs.reverse.mkString("\n")
}

println("-----")
println(justify("miles is cool", 4))
println("-----")

// spaces needed = (number of words - 1). spacing availalbe = (width - spaces_needed)
// spacing available / spaces_needed (mod trickery)
