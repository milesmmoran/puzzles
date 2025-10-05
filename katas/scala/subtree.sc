// https://leetcode.com/problems/subtree-of-another-tree/description/

case class TreeNode(value: Int, left: TreeNode = null, right: TreeNode = null)

def printTree(root: TreeNode): Unit = {
  if (root == null) return

  val levels   = collectLevels(root)
  val height   = levels.length
  val maxWidth = math.pow(2, height).toInt * 2

  for (i <- levels.indices) {
    val level   = levels(i)
    val spacing = maxWidth / math.pow(2, i + 1).toInt

    // node values
    val nodesLine = level
      .map {
        case null => " "
        case node => node.value.toString
      }
      .mkString(" " * spacing.toInt)

    // connector lines (/ \)
    println(" " * (spacing / 2).toInt + nodesLine)

    if (i < height - 1) {
      val connectors = level
        .map {
          case null => "  "
          case node =>
            val left  = if (node.left != null) "/" else " "
            val right = if (node.right != null) "\\" else " "
            s"$left$right"
        }
        .mkString(" " * (spacing - 1).toInt)
      println(" " * (spacing / 2).toInt + connectors)
    }
  }
}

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
printTree(node1)

// subRoot
val nodea3 = TreeNode(2)
val nodea2 = TreeNode(1)
val nodea1 = TreeNode(4, nodea2, nodea3)

println("============")
printTree(nodea1)

println("============")
println(Solution.isSubtree(node1, nodea1))

// Revisit, this isn't the optimal solution. We can traverse and hash.
