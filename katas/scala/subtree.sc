// https://leetcode.com/problems/subtree-of-another-tree/description/
//> using file _tree.sc
import _tree._

object Solution {
  private def isSameTree(p: TreeNode, q: TreeNode): Boolean = {
    (p, q) match {
      case (null, null)            => true
      case (null, _)               => false
      case (_, null)               => false
      case _ if p.value == q.value => isSameTree(p.left, q.left) && isSameTree(p.right, q.right)
      case _                       => false
    }
  }

  def isSubtree(root: TreeNode, subRoot: TreeNode): Boolean = {
    def traverse(hd: TreeNode): Boolean = {
      hd match {
        case null => false
        case _    => {
          val isSame = isSameTree(hd, subRoot)
          isSame match {
            case true  => true
            case false => traverse(hd.left) || traverse(hd.right)
          }

        }
      }
    }
    traverse(root)
  }
}

// root
val tree1 = Tree.create(1, 2, 3)
val tree2 = Tree.create(2)

Tree.log(tree1)

Tree.log(tree2)

println(Solution.isSubtree(tree1, tree2))

// Revisit, this isn't the optimal solution. We can traverse and hash.
