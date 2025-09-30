import scala.collection.mutable.HashSet
class ListNode(_x: Int = 0, _next: ListNode = null) {
  var next: ListNode = _next
  var x: Int         = _x
}

// Optimal solution.
// Not tail recursive...
// def mergeTwoLists(list1: ListNode, list2: ListNode): ListNode = {
//   if (list1 == null) return list2
//   if (list2 == null) return list1
//
//   if (list1.x <= list2.x) {
//     list1.next = mergeTwoLists(list1.next, list2)
//     list1
//   } else {
//     list2.next = mergeTwoLists(list1, list2.next)
//     list2
//   }
// }

// def hasCycle(head: ListNode): Boolean = {
//   val m = new HashSet[ListNode]
//   _hasCycle(head, m)
// }
//
// // supoptimal: space(1) (also map should just take the node)
// def _hasCycle(head: ListNode, set: HashSet[ListNode]): Boolean = {
//   if (head.next == null) {
//     false
//   } else {
//     if (set.contains(head)) {
//       true
//     } else {
//       set.add(head)
//       _hasCycle(head.next, set)
//     }
//   }
// }

// def hasCycle(head: ListNode): Boolean = {
//   val m = new HashSet[ListNode]
//   _hasCycle(head, head)
// }

// def hasCycle(head: ListNode): Boolean = {
//   var slow = head
//   var fast = head
//   while (fast != null && fast.next != null) {
//     slow = slow.next
//     fast = fast.next.next
//     if (slow == fast) return true
//   }
//   false
// }

// supoptimal: space(1) (also map should just take the node)
// def _hasCycle(slow: ListNode, fast: ListNode): Boolean = {
//   val slow1 = slow.next
//   if (slow1 == null) {
//     false
//   } else {
//     val fast1 = fast.next
//     if (fast1 == null) {
//       false
//     } else {
//       val fast2 = fast1.next
//       if (fast2 == null) {
//         false
//       } else {
//         if (fast1 == fast2) {
//           true
//         } else {
//           _hasCycle(slow1, fast2)
//         }
//       }
//     }
//   }
// }

val two = ListNode(1)
val one = ListNode(0, two)

println(hasCycle(one))

import scala.annotation.tailrec

// assuming a Java-style node with: class ListNode(var next: ListNode)

def hasCycle(head: ListNode): Boolean = {
  @tailrec
  def go(slow: ListNode, fast: ListNode): Boolean = {
    // base cases: if fast can't move two steps, there's no cycle
    if (fast == null || fast.next == null) false
    else {
      val s1 = slow.next
      val f1 = fast.next.next
      // Reference equality
      if (s1 eq f1) true // collision ⇒ cycle
      else go(s1, f1)    // tail call (JVM optimizes to a loop)
    }
  }
  // start both at head
  go(head, head)
}
