//> using file _tree.sc
import _tree._

def invertTree(head: TreeNode): TreeNode = {
  head match {
    case null => null
    case _    => {
      val right = head.right
      val left  = head.left;
      head.right = invertTree(left)
      head.left = invertTree(right)
      head
    }
  }
}
val l = TreeNode(3)
val r = TreeNode(2)
val h = TreeNode(3, l, r)

Tree.log(h)
