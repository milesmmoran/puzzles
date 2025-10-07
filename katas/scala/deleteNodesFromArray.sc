//> using file _linkedList.sc
import scala.annotation.tailrec
import scala.collection.immutable.HashSet
import _linkedList._

// noisier than the solution GPT offered. Specifically setting previous.
// The modifications to previous can be handles post traversal.
object Solution {
  def modifiedList(nums: Array[Int], head: ListNode): ListNode = {
    val set = nums.toSet
    @tailrec()
    def go(hd: ListNode, prev: ListNode): Unit = {
      hd match {
        case null                      => ()
        case _ if (set.contains(hd.x)) => {
          prev.next = null
          // only need this for last entry
          go(hd.next, prev)
        }
        case _ => {
          // only need this to set the orignal dummy to next (bad)
          prev.next = hd
          go(hd.next, hd)
        }
      }
    }
    val dummy = ListNode()
    go(head, dummy)
    dummy.next
  }
}

val p1 = LinkedList.create(1, 2, 3, 4, 5)
val a1 = Array(1, 2, 3)

val s1 = Solution.modifiedList(a1, p1)

LinkedList.log(s1)

val p2 = LinkedList.create(1, 2, 1, 2, 1, 2)
val a2 = Array(1)

val s2 = Solution.modifiedList(a2, p2)

LinkedList.log(s2)

val p3 = LinkedList.create(1, 2, 3, 4)
val a3 = Array(5)

val s3 = Solution.modifiedList(a3, p3)

LinkedList.log(s3)

val p4 = LinkedList.create(2, 10, 9)
val a4 = Array(9, 2, 5)

val s4 = Solution.modifiedList(a4, p4)

LinkedList.log(s4)
