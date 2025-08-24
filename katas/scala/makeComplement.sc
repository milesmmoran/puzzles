def makeComplement(dna: String): String = {
  def go(str: List[Char], acc: List[Char]): List[Char] = {
    str match {
      case Nil         => acc.reverse
      case 'A' :: tail => go(tail, 'T' :: acc)
      case 'T' :: tail => go(tail, 'A' :: acc)
      case 'C' :: tail => go(tail, 'G' :: acc)
      case 'G' :: tail => go(tail, 'C' :: acc)
    }
  }
  go(dna.toList, Nil).mkString
}

def makeComplement2(dna: String): String = {
  dna.map(x =>
    x match {
      case 'T' => 'A'
      case 'A' => 'T'
      case 'C' => 'G'
      case 'G' => 'C'
    }
  )
}
