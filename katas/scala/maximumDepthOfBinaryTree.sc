//> using file _tree.sc
import _tree._

object Solution {
  def maxDepth(root: TreeNode): Int = {
    def go(node: TreeNode, count: Int): Int = {
      node match {
        case null => count
        case _    => Math.max(go(node.left, count + 1), go(node.right, count + 1))
      }
    }

    go(root, 0)
  }
}

val p1 = Tree.create(1, 2, 3, 4, 5)

Tree.log(p1)

val s1 = Solution.maxDepth(p1)

println()
