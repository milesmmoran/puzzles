import scala.annotation.tailrec
class ListNode(_x: Int = 0, _next: ListNode = null) {
  var next: ListNode = _next
  var x: Int         = _x
}
object Solution {
  def reverseList(head: ListNode): ListNode = {
    rev(head, null)
  }
}

@tailrec
def rev(head: ListNode, prev: ListNode = null): ListNode = {
  if (head != null) {
    val next = head.next;
    head.next = prev;
    rev(next, head)
  } else {
    prev;
  }
}

val five  = ListNode(5, null)
val four  = ListNode(4, five)
val three = ListNode(3, four)
val two   = ListNode(2, three)
val one   = ListNode(1, two)

println(Solution.reverseList(one).x)
