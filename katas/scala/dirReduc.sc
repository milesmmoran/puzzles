enum Direction:
  case North
  case South
  case East
  case West

def dirReduc(xs: Seq[Direction]): Seq[Direction] = {
  def go(xs: Seq[Direction], acc: List[Direction]): Seq[Direction] = {
    (acc, xs) match {
      case (_, Nil)                                => acc.reverse
      case (hd :: rest, hd2 :: rest2) if hd == hd2 => go(rest2, acc)
      //
      case (Direction.South :: rest2, Direction.North :: rest) => go(rest, rest2)
      case (Direction.North :: rest2, Direction.South :: rest) => go(rest, rest2)
      case (Direction.East :: rest2, Direction.West :: rest)   => go(rest, rest2)
      case (Direction.West :: rest2, Direction.East :: rest)   => go(rest, rest2)
      case (_, hd :: rest)                                     => go(rest, hd :: acc)
    }

  }
  go(xs, List.empty[Direction])
}

println(dirReduc(List(Direction.South, Direction.North, Direction.North, Direction.South, Direction.West)))
