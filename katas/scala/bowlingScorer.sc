// This doesn't work
val game: List[Int | Char] = List(
  'X',           // frame 1 strike
  7, '/',        // frame 2 spare
  9, 0,          // frame 3 open (9 and miss)
  'X',           // frame 4 strike
  0, 8,          // frame 5 open (miss and 8)
  8, '/',        // frame 6 spare
  0, 6,          // frame 7 open
  'X',           // frame 8 strike
  'X',           // frame 9 strike
  'X', 8, '/', 6 // frame 10: strike + spare + 6
)

def score(scores: List[Int | Char]): Int = {
  def getScore(score: Int | Char) = {
    score match {
      case (s: Int) => s
      case 'X'      => 10
      case '/'      => 10
      case _        => 0
    }
  }
  def go(arr: List[Int | Char], score: Int): Int = {
    arr match {
      case 'X' :: nex1 :: nex2 :: rst => go(nex1 :: nex2 :: rst, score + getScore('X') + getScore(nex1) + getScore(nex2))
      // return
      case 'X' :: nex1 :: Nil => getScore('X') + getScore(nex1)
      case 'X' :: Nil         => getScore('X')
      // rest
      case (hd: Int) :: '/' :: nex1 :: rst => go(nex1 :: rst, getScore('/') + getScore(nex1))
      case (hd: Int) :: rst                => go(rst, score + getScore(hd))
      //
      case Nil   => score
      case c @ _ => ???
    }
  }
  go(scores, 0)
}

val s = score(game)
println(s)
