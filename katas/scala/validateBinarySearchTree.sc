//> using file _tree.sc

import _tree._
object Solution {
  def isValidBST(root: TreeNode): Boolean = {
    if (root == null) {
      return true
    }
    val l = root.left match {
      case null                               => true
      case _ if root.left.value >= root.value => false
      case _                                  => isValidBST(root.left)
    }
    val r = root.right match {
      case null                                => true
      case _ if root.right.value <= root.value => false
      case _                                   => isValidBST(root.right)
    }

    l && r
  }
}

val p1 = Tree.create(2, 1, 3)

Tree.log(p1)

val s1 = Solution.isValidBST(p1)

println(s1)

val p2 = Tree.create(5, 1, 4, null, null, 3, 6)

Tree.log(p2)

val s2 = Solution.isValidBST(p2)

println(s2)

val p3 = Tree.create(5, 4, 6, null, null, 3, 7)

Tree.log(p3)

val s3 = Solution.isValidBST(p3)

println(s3)
