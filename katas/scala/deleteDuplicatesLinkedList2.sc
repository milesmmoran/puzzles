//> using file _linkedList.sc
import _linkedList._

object Solution {
  def deleteDuplicates(head: ListNode): ListNode = {
    val dummy                                                        = ListNode()
    def go(hd: ListNode, prev: ListNode, deletee: Option[Int]): Unit = {
      (hd, deletee) match {
        case (null, _)                   => ()
        case (_, Some(v)) if (hd.x == v) => {
          go(hd.next, prev, deletee)
        }
        case (_, _) if hd.next == null && prev != null => {
          prev.next = hd
        }
        case (_, _) if hd.x == hd.next.x => {
          if (prev != null) {
            prev.next = null
          }
          go(hd.next.next, prev, Some(hd.x))
        }
        case (_, _) => {
          if (dummy.next == null) {
            dummy.next = hd
          }
          if (prev != null) {
            prev.next = hd
          }
          go(hd.next, hd, None)
        }
      }

    }
    go(head, null, None)
    dummy.next;
  }
}

// val l = LinkedList.create(List(1, 1, 1, 2, 3))

val l = LinkedList.create(List(1))

val d = Solution.deleteDuplicates(l)

LinkedList.log(l)
LinkedList.log(d)
