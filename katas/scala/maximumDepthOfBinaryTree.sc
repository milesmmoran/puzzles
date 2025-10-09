//> using file _tree.sc
import scala.collection.mutable.Queue
import _tree._

// object Solution {
//   def maxDepth(root: TreeNode): Int = {
//     def go(node: TreeNode, count: Int): Int = {
//       node match {
//         case null => count
//         case _    => Math.max(go(node.left, count + 1), go(node.right, count + 1))
//       }
//     }
//
//     go(root, 0)
//   }
// }
//
//
// println()
def bfs(root: TreeNode): Int = {
  if (root == null) {
    return 0
  }
  val q     = Queue(root)
  var depth = 0
  while (q.nonEmpty) {
    val size = q.size
    for (_ <- 0 until size) {
      val node = q.dequeue()
      if (node.left != null) q.enqueue(node.left)
      if (node.right != null) q.enqueue(node.right)
    }
    depth += 1
  }
  depth
}

val p1 = Tree.create(1, 2, 3, 4, 5)

Tree.log(p1)

val s1 = bfs(p1)

println("===")
println(s1)
