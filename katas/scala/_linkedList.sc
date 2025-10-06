class ListNode(_x: Int = 0, _next: ListNode = null) {
  var next: ListNode = _next
  var x: Int         = _x
}

object LinkedList {
  def log(hd: ListNode): Unit = {
    if (hd == null) println("(empty list)")
    else {
      val sb  = new StringBuilder
      var cur = hd
      while (cur != null) {
        sb.append(cur.x)
        if (cur.next != null) sb.append(" -> ")
        cur = cur.next
      }
      println(sb.toString)
    }
  }

  def create(vals: List[Int]): ListNode = {
    _create(vals.toList)
  }

  def create(vals: Int*): ListNode = {
    _create(vals.toList)
  }

  def _create(vals: List[Int]): ListNode = {
    val dummy                                    = ListNode(0)
    def go(head: ListNode, arr: List[Int]): Unit = {
      arr match {
        case hd :: rest => {
          val newVal = ListNode(hd)
          head.next = newVal
          go(newVal, rest)
        }
        case Nil => ()
      }

    }
    go(dummy, vals)
    dummy.next
  }
}
