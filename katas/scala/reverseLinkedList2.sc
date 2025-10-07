//> using file _linkedList.sc
import _linkedList._

object Solution {
  def reverseList(head: ListNode) = {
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

  def reverseBetween(head: ListNode, l: Int, r: Int) = {
    val left  = l - 1
    val right = r - 1
    if (head == null || head.next == null || l == r) {
      head
    } else {
      def go(hd: ListNode, prev: ListNode = null, i: Int, preReverse: ListNode, reverseStart: ListNode): Unit = {
        hd match {
          case null          => ()
          case _ if i < left => {
            prev.next = hd
            go(hd.next, hd, i + 1, null, null)
          }
          //
          case _ if i == left => {
            go(hd.next, hd, i + 1, prev, hd)
          }
          case _ if i == right => {
            val next = hd.next
            hd.next = null;
            val reversed = reverseList(reverseStart)
            preReverse.next = reversed
            reverseStart.next = next
          }
          case _ => go(hd.next, hd, i + 1, preReverse, reverseStart)
        }
      }
      val dummy = ListNode()
      go(head, dummy, 0, null, null)
      dummy.next
    }
  }
}

val p1 = LinkedList.create(1, 2, 3, 4, 5)

val s1 = Solution.reverseBetween(p1, 2, 4)

LinkedList.log(s1)

val p2 = LinkedList.create(5)

val s2 = Solution.reverseBetween(p2, 1, 1)

LinkedList.log(s2)
