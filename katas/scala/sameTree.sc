//> using file "./toolbelt/tree.sc"

object Solution {
  def isSameTree(p: TreeNode, q: TreeNode): Boolean = {
    (p, q) match {
      case _ if p.value == q.value => isSameTree(p.left, q.left) && isSameTree(p.right, q.right)
      case _                       => false
    }
  }
}
