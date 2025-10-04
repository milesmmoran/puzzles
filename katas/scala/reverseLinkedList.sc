import scala.annotation.tailrec
class ListNode(_x: Int = 0, _next: ListNode = null) {
  var next: ListNode = _next
  var x: Int         = _x
}
// object Solution {
//   def reverseList(head: ListNode): ListNode = {
//     rev(head, null)
//   }
// }
//
// @tailrec
// def rev(head: ListNode, prev: ListNode = null): ListNode = {
//   if (head != null) {
//     val next = head.next;
//     head.next = prev;
//     rev(next, head)
//   } else {
//     prev;
//   }
// }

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
