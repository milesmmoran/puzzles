//> using file _linkedList.sc
import _linkedList._
class Node(var _value: Int) {
  var value: Int   = _value
  var next: Node   = null
  var random: Node = null
}

object Solution {
  def copyRandomList(_head: Node): Node = {
    val dummy                            = Node(3)
    def go(node: Node, prev: Node): Unit = {
      val clone = Node()
    }
    go(_head, dummy)
    dummy.next

  }

}
