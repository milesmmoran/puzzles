//> using file _tree.sc
import _tree._

object Solution {
  def isSameTree(p: TreeNode, q: TreeNode): Boolean = {
    (p, q) match {
      case (null, null)            => true
      case (_, null)               => false
      case (null, _)               => false
      case _ if p.value == q.value => isSameTree(p.left, q.left) && isSameTree(p.right, q.right)
      case _                       => false
    }
  }
}

val tree1 = Tree.create(1, 2, 3, 4)

Tree.log(tree1)

val tree2 = Tree.create(1, 2, 3, 3)
Tree.log(tree2)

println(Solution.isSameTree(tree1, tree2))
