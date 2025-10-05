//> using file _linkedList.sc
import scala.collection.mutable.HashSet
import _linkedList._

def getIntersectionNode(headA: ListNode, headB: ListNode): ListNode = {
  var a                      = headA;
  var b                      = headB;
  val m                      = new HashSet[ListNode]()
  var intersection: ListNode = null
  while (intersection == null) {
    if (m.contains(a)) {
      intersection = a
    } else if (m.contains(b)) {
      intersection = b
    } else {
      m.add(a)
      m.add(b)
      a = a.next
      b = b.next
    }
  }
  intersection
}

def getIntersectionNode2(headA: ListNode, headB: ListNode): ListNode = {
  var a = headA;
  var b = headB;
  while (a ne b) {
    a = if (a == null) headB else a.next
    b = if (b == null) headA else b.next
  }
  a
}

val one = LinkedList.create(List(1, 2))
val two = LinkedList.create(List(1, 2))

LinkedList.log(one)
LinkedList.log(two)

val solution2 = getIntersectionNode2(one, two)

assert(solution2 == null, "Intersection does not exist")

println(solution2)
