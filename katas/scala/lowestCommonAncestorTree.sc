//> using file _tree.sc
import _tree._
object Solution {
  def lowestCommonAncestor(root: TreeNode, p: Int, q: Int): Int = {
    def dfs(node: TreeNode): (Boolean, Option[Int]) = {
      if (node == null) {
        (false, None)
      }

      val isMatch = node.value == p || node.value == q
      val left    = dfs(node.left);
      val right   = dfs(node.right)

      (left, right) match {
        case ((_, Some(x)), _)                 => (false, Some(x))
        case (_, (_, Some(x)))                 => (false, Some(x))
        case ((true, _), (true, _))            => (false, Some(node.value))
        case ((true, _), _) if isMatch == true => (true, Some(node.value))
        case (_, (true, _)) if isMatch == true => (true, Some(node.value))
        case ((true, _), _)                    => (true, None)
        case (_, (true, _))                    => (true, None)
        case _                                 => (isMatch, None)
      }
    }
    val (_, depth) = dfs(root)
    depth match {
      case Some(n) => n
      case _       => throw new Exception("oopsy")
    }
  }
}

val p1 = Tree.create(5, 3, 8, 1, 4, 7, 9, null, 2)

Tree.log(p1)

val s1 = Solution.lowestCommonAncestor(p1, 3, 8)

println("===")
println(s1)

val p2 = Tree.create(5, 3, 8, 1, 4, 7, 9, null, 2)

Tree.log(p2)

val s2 = Solution.lowestCommonAncestor(p2, 3, 4)

println("===")
println(s2)
