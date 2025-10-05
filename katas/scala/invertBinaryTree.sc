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

val t = Tree.create(List(1, 2, 3, null, 1, null, 1, 1))

Tree.log(t)
