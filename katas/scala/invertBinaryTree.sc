//> using file _tree.sc
import scala.annotation.tailrec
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

val p1 = Tree.create(1, 2, 3)

Tree.log(p1)

val s1 = invertTree(p1)

Tree.log(p1)
