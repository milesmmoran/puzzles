class TreeNode(_x: Int = 0, _left: TreeNode = null, _right: TreeNode = null) {
  var left: TreeNode  = _left
  var right: TreeNode = _right
  var value: Int      = _x
}

object Tree {

  /** Convenience variant: varargs (so you can do Tree.create(1, null, 2, 3)) */
  def create(values: Integer*): TreeNode = _create(values.toSeq)

  def create(values: List[Integer]): TreeNode = _create(values)

  /** Core builder: Create a tree from level-order data with nulls for missing nodes. */
  def _create(values: Seq[Integer]): TreeNode = {
    import scala.collection.mutable
    if (values.isEmpty || values.head == null) return null

    val root = new TreeNode(values.head)
    val q    = mutable.Queue[TreeNode](root)
    var i    = 1

    while (i < values.length && q.nonEmpty) {
      val n = q.dequeue()

      if (i < values.length) {
        val lv = values(i)
        if (lv != null) {
          val l = new TreeNode(lv)
          n.left = l
          q.enqueue(l)
        }
        i += 1
      }

      if (i < values.length) {
        val rv = values(i)
        if (rv != null) {
          val r = new TreeNode(rv)
          n.right = r
          q.enqueue(r)
        }
        i += 1
      }
    }

    root
  }

  def log(root: TreeNode): Unit = {
    if (root == null) { println("(empty)"); return }

    def height(n: TreeNode): Int =
      if (n == null) 0 else 1 + math.max(height(n.left), height(n.right))

    val h     = height(root)
    val width = math.pow(2, h + 1).toInt // generous canvas width

    var level: List[(TreeNode, Int)] = List((root, width / 2))
    var lvl                          = 1

    while (level.exists(_._1 != null) && lvl <= h) {
      val line   = Array.fill[Char](width + 1)(' ')
      val branch = Array.fill[Char](width + 1)(' ')
      val offset = math.pow(2, (h - lvl)).toInt

      // draw nodes
      level.foreach { case (node, x) =>
        if (node != null) {
          val s     = node.value.toString
          val start = math.max(0, math.min(width, x - s.length / 2))
          s.zipWithIndex.foreach { case (ch, i) =>
            val idx = start + i
            if (idx >= 0 && idx <= width) line(idx) = ch
          }
        }
      }
      println(new String(line).rstrip)

      // draw branches
      level.foreach { case (node, x) =>
        if (node != null && offset >= 1) {
          val lx = x - offset
          val rx = x + offset
          if (node.left != null)
            branch((x + lx) / 2) = '/'
          if (node.right != null)
            branch((x + rx) / 2) = '\\'
        }
      }

      val nextLevel = level.flatMap {
        case (null, _) => List((null, 0), (null, 0))
        case (node, x) =>
          val lx = x - offset
          val rx = x + offset
          List((node.left, lx), (node.right, rx))
      }

      if (nextLevel.exists(_._1 != null))
        println(new String(branch).rstrip)

      level = nextLevel
      lvl += 1
    }
  }

  implicit class StripRight(s: String) {
    def rstrip: String = s.replaceAll("\\s+$", "")
  }
}
