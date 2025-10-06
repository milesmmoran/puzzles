//> using file _linkedList.sc
import _linkedList._

// https://leetcode.com/problems/swap-nodes-in-pairs/?envType=problem-list-v2&envId=linked-list
object Solution {
  def swapPairs(_head: ListNode): ListNode = {
    val dummy = ListNode(0, _head)

    import scala.annotation.tailrec

    @tailrec()
    def go(hd: ListNode, prev: ListNode): ListNode = {
      hd match {
        //
        case null                 => dummy.next
        case _ if hd.next == null => dummy.next
        //
        case _ => {
          val nx   = hd.next
          val nxnx = hd.next.next

          nx.next = hd
          prev.next = nx
          hd.next = nxnx

          go(nxnx, hd)
        }
      }
    }
    go(_head, dummy)
  }
}

val l1 = LinkedList.create(1, 2, 3, 4)

val s1 = Solution.swapPairs(l1)

LinkedList.log(s1)

val l2 = LinkedList.create(1)

val s2 = Solution.swapPairs(l2)

LinkedList.log(s2)

val l3 = LinkedList.create(1, 2, 3)

val s3 = Solution.swapPairs(l3)

LinkedList.log(s3)
