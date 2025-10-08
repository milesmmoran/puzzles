//> using file _tree.sc
import _tree._

object Solution {
  def flatten(root: TreeNode): Unit = {
    def go(hd: TreeNode): TreeNode = {
      hd match {
        case null => hd
        case _    => {
          val left  = hd.left
          val right = hd.right
          (left, right) match {
            case (null, null) => hd
            case _            => {
              hd.left = null
              hd.right = left

              val l = go(left)
              val r = go(right)

              val farthest = (l, r) match {
                case (l, null) => l
                case (null, r) => r
                case (_, _)    => r
              }
              right.right = farthest
              farthest
            }

          }

        }
      }
    }
    go(root)
  }
}

val x = Tree.create(1, 2, 5, 3, 4, null, 6)
println("Before")
Tree.log(x)
Solution.flatten(x)
println("After")
Tree.log(x)
