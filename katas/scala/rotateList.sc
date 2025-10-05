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

def splitAt(head: ListNode, index: Int): (ListNode, ListNode) = {
  def go(hd: ListNode, i: Int): (ListNode, ListNode) = {
    i match {
      case _ if i == index - 1 => {
        val h2 = hd.next;
        hd.next = null;
        (head, h2)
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

object Solution {
  def rotateRight(head: ListNode, k: Int): ListNode = {
    if (head == null || head.next == null || k == 0) {
      return head
    }

    val length = getLength(head)

    println(s"length: $length")

    val rotations = (k % length) + 1

    println(s"rotations: $rotations")

    val split = splitAt(head, rotations)

    println(split._1.x)

    println(split._2.x)

    link(split._2, split._1)
  }
}

val linkedList = LinkedList.createLinkedList(List(1, 2))

val head = Solution.rotateRight(linkedList, 1)

LinkedList.log(head)
