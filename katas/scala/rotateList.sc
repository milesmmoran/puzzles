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

  def severAt(head: ListNode, index: Int): ListNode = {
    println(s"split at ${index}")
    def go(hd: ListNode, i: Int): ListNode = {
      i match {
        case _ if i == index => {
          val h2 = hd.next;
          hd.next = null;
          println(s"h2 $h2")
          h2
        }
        case _ => go(hd.next, i + 1)
      }
    }
    go(head, 0)
  }

  def link(start: ListNode, end: ListNode) = {
    val dummy                     = ListNode(0, start);
    def go(s: ListNode): ListNode = {
      s.next match {
        case null => s
        case _    => go(s.next)
      }
    }
    val e = go(start)
    e.next = end
    dummy.next
  }

  def rotateRight(head: ListNode, k: Int): ListNode = {
    if (head == null || head.next == null) {
      return head
    }
    val length = getLength(head)
    val r      = k % length

    println(s"length: $length")
    println(s"rotations: $r")

    if (r == 0) {
      return head
    }

    val i = length - 1 - r

    val newStart = severAt(head, i)

    link(newStart, head)
  }
}

val p1 = LinkedList.create(List(1, 2, 3, 4, 5))
val s1 = Solution.rotateRight(p1, 2)
LinkedList.log(s1)
assert(s1.x == 4, "Test 1")

println("----")

val p2 = LinkedList.create(List(0, 1, 2))
val s2 = Solution.rotateRight(p2, 4)
assert(s2.x == 2, "Test 2")

println("----")

val p3 = LinkedList.create(List(1, 2))
val s3 = Solution.rotateRight(p3, 2)
assert(s3.x == 1, "Test 3")
