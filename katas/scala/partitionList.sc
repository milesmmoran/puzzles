//> using file _linkedList.sc
import _linkedList._

object Solution {
  def partition(_head: ListNode, x: Int): ListNode = {
    def split(hd: ListNode, h1: ListNode, h2: ListNode, p2: ListNode): (ListNode, ListNode) = {
      hd match {
        case null => {
          (h1, p2)
        }
        case _ if hd.x < x => {
          val next = hd.next;
          hd.next = null;
          h1.next = hd;
          split(next, hd, h2, p2)
        }
        case _ => {
          val next = hd.next;
          hd.next = null;
          h2.next = hd;
          if (p2 == null) {
            split(next, h1, hd, hd)
          } else {
            split(next, h1, hd, p2)
          }
        }
      }
    }
    val d1       = ListNode()
    val d2       = ListNode()
    val (p1, p2) = split(_head, d1, d2, null)

    p1.next = p2
    d1.next
  }
}

val l1 = LinkedList.create(1, 4, 3, 2, 5, 2)

val s1 = Solution.partition(l1, 3)

LinkedList.log(s1)

val l2 = LinkedList.create(1, 2)

val s2 = Solution.partition(l2, 2)

LinkedList.log(s2)
