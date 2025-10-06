//> using file _linkedList.sc
import scala.annotation.tailrec
import _linkedList._

object Solution {
  def deleteDuplicates(head: ListNode): ListNode = {
    val dummy = ListNode()
    @tailrec
    def go(hd: ListNode, prev: ListNode, deletee: Option[Int]): Unit = {
      (hd, deletee) match {
        case (null, _)                 => ()
        case (_, Some(d)) if hd.x == d => {
          go(hd.next, prev, deletee)
        }
        // initial finding
        case (_, _) if hd.next != null && hd.x == hd.next.x => {
          if (prev != null) {
            prev.next = null
          }
          go(hd.next, prev, Some(hd.x))
        }
        case (_, _) => {
          if (dummy.next == null) {
            dummy.next = hd;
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

val p1 = LinkedList.create(List(1, 1, 1, 2, 3))
val s1 = Solution.deleteDuplicates(p1)

LinkedList.log(p1)
LinkedList.log(s1)

val p2 = LinkedList.create(List(1))
val s2 = Solution.deleteDuplicates(p2)

LinkedList.log(p2)
LinkedList.log(s2)

val p3 = LinkedList.create(List(1, 2, 3, 3, 4, 4, 5))
LinkedList.log(p3)
val s3 = Solution.deleteDuplicates(p3)
LinkedList.log(s3)
