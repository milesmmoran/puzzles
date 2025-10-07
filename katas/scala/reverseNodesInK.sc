//> using file _linkedList.sc
import _linkedList._

def getLength(head: ListNode = null) = {
  def go(hd: ListNode, count: Int): Int = {
    hd match {
      case null => count
      case _    => go(hd.next, count + 1)
    }
  }
  go(head, 0)
}

object Solution {
  def reverseKGroup(head: ListNode, k: Int): ListNode = {
    // Fast pointer?
    val length = getLength(head)

    // This is dubious, but seems to make sense.
    // Index of the last instance of a reverse partition
    val last = length - (length % k)
    println(s"Last: $last")

    def go(node: ListNode, i: Int): Unit = {
      val mod = i % k
      node match {
        case null => {
          println("Done")
        }
        case _ if i >= last => {
          println(s"Passed Last Partition $i: Done")
        }
        case _ if mod == 0 => {
          println(s"Starting Partition $i")
          go(node.next, i + 1)
        }
        case _ if mod == k - 1 => {
          println(s"Ending Partition $i")
          go(node.next, i + 1)
        }
        case _ => {
          println("Other")
          go(node.next, i + 1)
        }
      }
    }

    go(head, 0)
    head
  }
}

val p1 = LinkedList.create(1, 2, 3, 4, 5)
val s1 = Solution.reverseKGroup(p1, 2)
