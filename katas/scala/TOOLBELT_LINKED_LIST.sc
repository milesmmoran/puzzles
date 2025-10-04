class ListNode(_x: Int = 0, _next: ListNode = null) {
  var next: ListNode = _next
  var x: Int         = _x
}

def traverseAndLog(hd: ListNode): Unit = {
  if (hd == null) {
    ()
  } else {
    println(hd.x)
    traverseAndLog(hd.next)
  }
}

def createLinkedList(vals: List[Int]): ListNode = {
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
