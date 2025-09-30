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

def mergeTwoLists(list1: ListNode, list2: ListNode): ListNode = {
  val dummy = new ListNode(0, null)

  def m(l1: ListNode, l2: ListNode, hd: ListNode): ListNode = {
    (l1, l2) match {
      case (null, null) =>
        dummy.next
      case (_, null) =>
        hd.next = l1
        dummy.next
      case (null, _) =>
        hd.next = l2
        dummy.next
      case _ if l1.x <= l2.x =>
        val next = l1.next
        hd.next = l1
        m(next, l2, l1)
      case _ =>
        val next = l2.next
        hd.next = l2
        m(l1, next, l2)
    }
  }

  m(list1, list2, dummy)
}
