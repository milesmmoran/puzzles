//> using file _tree.sc
import scala.collection.mutable.Queue
import _tree._

def bfs(root: TreeNode): Unit = {
  if (root == null) return

  val q = Queue[TreeNode](root)

  while (q.nonEmpty) {
    val node = q.dequeue()
    println(node.value)

    if (node.left != null) q.enqueue(node.left)
    if (node.right != null) q.enqueue(node.right)
  }
}
