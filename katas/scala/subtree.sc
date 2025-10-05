// https://leetcode.com/problems/subtree-of-another-tree/description/
//> using file _tree.sc
import _tree._

case class TreeNode(value: Int, left: TreeNode = null, right: TreeNode = null)

def collectLevels(root: TreeNode): List[List[TreeNode]] = {
  def loop(level: List[TreeNode]): List[List[TreeNode]] = {
    if (level.forall(_ == null)) Nil
    else {
      val next = level.flatMap {
        case null => List(null, null)
        case node => List(node.left, node.right)
      }
      level :: loop(next)
    }
  }
  loop(List(root))
}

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
val node3 = TreeNode(5)
val node4 = TreeNode(1)
val node5 = TreeNode(2)
val node2 = TreeNode(4, node4, node5)
val node1 = TreeNode(3, node2, node3)

println("============")
Tree.log(node1)

// subRoot
val nodea3 = TreeNode(2)
val nodea2 = TreeNode(1)
val nodea1 = TreeNode(4, nodea2, nodea3)

println("============")
Tree.log(nodea1)

println("============")
println(Solution.isSubtree(node1, nodea1))

// Revisit, this isn't the optimal solution. We can traverse and hash.
