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

def getLength(head: ListNode = null) = {
  def go(hd: ListNode, count: Int): Int = {
    hd match {
      case null => count
      case _    => go(hd.next, count + 1)
    }
  }
  go(head, 0)
}

def removeNthFromEnd(head: ListNode, index: Int): ListNode = {
  val removeAtIndex                                  = getLength(head) - index
  var ret                                            = head;
  def go(hd: ListNode, prev: ListNode, i: Int): Unit = {
    removeAtIndex match {
      case 0 => {
        ret = head.next
      }
      case _ if i == removeAtIndex => {
        prev.next = hd.next
      }
      case _ => go(hd.next, hd, i + 1)
    }
  }
  go(head, null, 0)
  ret
}

// TODO: Create a func that just takes a list of int values and returns a linked list. That simple.

val l = createLinkedList(List(1, 2))
println("before")
traverseAndLog(l)

val r = removeNthFromEnd(l, 1)
println("after")
traverseAndLog(r)

object Solution {
  def getLength(head: ListNode = null) = {
    def go(hd: ListNode, count: Int): Int = {
      hd match {
        case null => count
        case _    => go(hd.next, count + 1)
      }
    }
    go(head, 0)
  }

  def removeNthFromEnd(head: ListNode, index: Int): ListNode = {
    val removeAtIndex                                  = getLength(head) - index
    var ret                                            = head;
    def go(hd: ListNode, prev: ListNode, i: Int): Unit = {
      removeAtIndex match {
        case 0 => {
          ret = head.next
        }
        case _ if i == removeAtIndex => {
          prev.next = hd.next
        }
        case _ => go(hd.next, hd, i + 1)
      }
    }
    go(head, null, 0)
    ret
  }
}
