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

val five  = ListNode(5, null)
val four  = ListNode(4, five)
val three = ListNode(3, four)
val two   = ListNode(2, three)
val one   = ListNode(1, two)

val reversed = reverseList(one)
println(reversed.x)
println(reversed.next.x)
println(reversed.next.next.x)
println(reversed.next.next.next.x)
println(reversed.next.next.next.next.x)
