//> using file _linkedList.sc
import _linkedList._

object Solution {
  def getLength(head: ListNode = null) = {
    def go(hd: ListNode, count: Int): Int = {
      hd match {
        case null => count
        case _    => go(hd.next, count + 1)
      }
    }
    go(head, 0)
  }
  def reverseKGroup(head: ListNode, k: Int): ListNode = {
    // Fast pointer?
    if (k == 1) {
      head
    } else {
      val length = getLength(head)

      // This is dubious, but seems to make sense.
      // Index of the last instance of a reverse partition
      val last = length - (length % k)

      def go(node: ListNode, prev: ListNode, i: Int, lastPartition: ListNode, partitionStart: ListNode): Unit = {
        val mod = i % k
        node match {
          case null           => {}
          case _ if i >= last => {
            lastPartition.next = node
          }
          case _ if mod == 0 => {
            val next = node.next
            node.next = null;
            go(next, node, i + 1, lastPartition, partitionStart)
          }
          case _ if mod == k - 1 => {
            val next = node.next
            node.next = prev;
            lastPartition.next = node
            go(next, node, i + 1, partitionStart, next)
          }
          case _ => {
            val next = node.next
            node.next = prev;
            go(next, node, i + 1, lastPartition, partitionStart)
          }
        }
      }

      val dummy = ListNode()

      go(head, dummy, 0, dummy, head)
      dummy.next
    }
  }
}

val p1 = LinkedList.create(1, 2, 3, 4, 5, 6, 7)
val s1 = Solution.reverseKGroup(p1, 2)

LinkedList.log(s1)
