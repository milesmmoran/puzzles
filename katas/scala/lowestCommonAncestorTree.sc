//> using file _tree.sc

import _tree._
object Solution {
  def lowestCommonAncestor(root: TreeNode, p: TreeNode, q: TreeNode): TreeNode = {
    def dfs(node: TreeNode): (Boolean, Option[TreeNode]) = {
      if (node == null) {
        return (false, None)
      }

      val isMatch = (node eq p) || (node eq q)
      val left    = dfs(node.left);
      val right   = dfs(node.right)

      (left, right) match {
        case ((_, Some(x)), _)                 => (false, Some(x))
        case (_, (_, Some(x)))                 => (false, Some(x))
        case ((true, _), (true, _))            => (false, Some(node))
        case ((true, _), _) if isMatch == true => (true, Some(node))
        case (_, (true, _)) if isMatch == true => (true, Some(node))
        case ((true, _), _)                    => (true, None)
        case (_, (true, _))                    => (true, None)
        case _                                 => (isMatch, None)
      }
    }
    val (_, depth) = dfs(root)
    depth match {
      case Some(node) => node
      case _          => throw new Exception("oopsy")
    }
  }
}
