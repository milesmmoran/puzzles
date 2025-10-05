class TreeNode(_x: Int = 0, _left: TreeNode = null, _right: TreeNode = null) {
  var left: TreeNode  = _left
  var right: TreeNode = _right
  var x: Int          = _x
}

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
