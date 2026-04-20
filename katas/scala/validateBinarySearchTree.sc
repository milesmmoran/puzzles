//> using file _tree.sc

import _tree._
def isValidBST(root: TreeNode): Boolean = {
  def go(n: TreeNode, low: Long, high: Long): Boolean =
    if (n == null) true
    else {
      val v = n.value.toLong
      (v > low) && (v < high) &&
      go(n.left, low, v) &&
      go(n.right, v, high)
    }
  go(root, Long.MinValue, Long.MaxValue)
}

// val p1 = Tree.create(2, 1, 3)
//
// Tree.log(p1)
//
// val s1 = Solution.isValidBST(p1)
//
// println(s1)
//
// val p2 = Tree.create(5, 1, 4, null, null, 3, 6)
//
// Tree.log(p2)
//
// val s2 = Solution.isValidBST(p2)
//
// println(s2)

val p3 = Tree.create(0, -1)

Tree.log(p3)

val s3 = isValidBST(p3)

println(s3)

// val p4 = Tree.create(3, 1, 5, 0, 2, 4, 6, null, null, null, 3)
//
// Tree.log(p4)
//
// val s4 = Solution.isValidBST(p4)
//
// println(s4)
