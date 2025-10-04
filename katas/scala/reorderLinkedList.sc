// https://neetcode.io/problems/reorder-linked-list?list=blind75
// You should aim for a solution with O(n) time and O(1) space, where n is the length of the given list.
import scala.annotation.tailrec

// The solution that comes to mind for me is going to be O(n) for both. One run to get references to all nodes. One run to to rearrange.
// https://www.youtube.com/watch?v=S5bfdUTrKLM

// The optimal solution is to:
// Reverse the second part of the array, and then merge the lists.
// Sub problem is: How to get middle of list (optimal is fast pointer, slow pointer)
//

class ListNode(_x: Int = 0, _next: ListNode = null) {
  var next: ListNode = _next
  var x: Int         = _x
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

def slowFast(head: ListNode): (ListNode, ListNode) = {
  if (head == null || head.next == null) return (head, null)

  def go(prev: ListNode, slow: ListNode, fast: ListNode): (ListNode, ListNode) = {
    // base case: fast is at the end (even length) or one before end (odd length)
    if (fast == null || fast.next == null) {
      val head2 = slow
      if (prev != null) prev.next = null // cut the list
      return (head, head2)
    }

    // recursive step: move slow by 1, fast by 2
    go(slow, slow.next, fast.next.next)
  }

  go(null, head, head)
}

def reorderList(head: ListNode) = {
  // Optimal done using slow pointer fast pointer
  val length = getLength(head)
  if (length < 2) {
    head
  } else {
    val (h1, h2) = splitAt(head, length / 2)
    //
    val reversedH2 = reverseList(h2)
    merge(h1, reversedH2)
  }
}

def merge(head1: ListNode, head2: ListNode): ListNode = {
  val dummy = new ListNode(0)

  @annotation.tailrec
  def go(l: ListNode, r: ListNode, tail: ListNode, takeLeft: Boolean): Unit = {
    (l, r, takeLeft) match {
      case (null, null, _) => ()
      case (rest, null, _) => tail.next = rest // append remainder, done
      case (null, rest, _) => tail.next = rest // append remainder, done

      case (l1, r1, true) =>
        tail.next = l1
        go(l1.next, r1, tail.next, false)

      case (l1, r1, false) =>
        tail.next = r1
        go(l1, r1.next, tail.next, true)
    }
  }

  go(head1, head2, dummy, takeLeft = true)
  dummy.next
}

def reverseList(head: ListNode) = {
  @tailrec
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

def getLength(head: ListNode = null) = {
  def go(hd: ListNode, count: Int): Int = {
    hd match {
      case null => count
      case _    => go(hd.next, count + 1)
    }
  }
  go(head, 0)
}
