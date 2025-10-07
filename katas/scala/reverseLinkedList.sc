//> using file _linkedList.sc
import _linkedList._

import scala.annotation.tailrec

def reverseList(head: ListNode) = {
  @tailrec
  def go(hd: ListNode, prev: ListNode = null): ListNode = {
    val next = hd.next;
    hd.next = prev;
    next match {
      case null => hd
      case _    => go(next, hd)
    }
  }
  go(head, null)
}

val p1 = LinkedList.create(1, 2, 3, 4, 5)

val s1 = reverseList(p1)

LinkedList.log(s1)
