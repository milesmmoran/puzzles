//> using file _tree.sc
import _tree._

/** Definition for a binary tree node. class TreeNode(_value: Int = 0, _left: TreeNode = null, _right: TreeNode = null) { var value: Int = _value var left: TreeNode = _left var right: TreeNode = _right }
  */
import scala.collection.mutable.Queue

object Solution {
  def levelOrder(root: TreeNode): List[List[Int]] = {
    val q = Queue(root)
    val l = List.newBuilder[List[Int]]
    if (root == null) {
      return l.result
    }

    while (!q.isEmpty) {
      val s  = q.size - 1
      val ll = List.newBuilder[Int]
      for (i <- 0 to s) {
        val n = q.dequeue
        ll += (n.value)
        if (n.left != null) q.enqueue(n.left)
        if (n.right != null) q.enqueue(n.right)
      }
      l += (ll.result)
    }

    val r = l.result
    r
  }
}
