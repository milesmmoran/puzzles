//> using file _linkedList.sc
import _linkedList._

object Solution {
  private def toList(l1: ListNode): List[Int] = {
    def go(hd: ListNode, acc: List[Int]): List[Int] = {
      hd match {
        case null => acc
        case _    => go(hd.next, hd.x :: acc)
      }
    }
    go(l1, Nil)
  }
  def addTwoNumbers(l1: ListNode, l2: ListNode): ListNode = {
    val one  = toList(l1)
    val two  = toList(l2)
    val oneS = one.toString()
    val twoS = one.toString()
    println(oneS)
    println(twoS)

    l1
  }
}
val l1       = LinkedList.create(List(1, 2, 3, 4))
val l2       = LinkedList.create(List(5, 5, 5, 5))
val solution = Solution.addTwoNumbers(l1, l2)

println(solution)

// Let's get back to this.
