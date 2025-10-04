class ListNode(_x: Int = 0, _next: ListNode = null) {
  var next: ListNode = _next
  var x: Int         = _x
}

object Solution {
  def mergeKLists(lists: Array[ListNode]) = {
    val dummy = ListNode()
    var hd    = dummy;

    var small = getSmallest(lists)
    while (small.isDefined) {
      val n        = small.get
      val smallest = lists(n)
      println(smallest.x)
      val next = smallest.next

      hd.next = smallest
      hd = smallest

      lists(n) = next
      small = getSmallest(lists)
    }

    dummy.next
  }

  def getSmallest(lists: Array[ListNode]): Option[Int] = {
    var smallestIndex: Option[Int] = None
    for (i <- 0 to lists.length - 1) {
      val node = lists(i)
      (smallestIndex, node) match {
        case (_, null) => ()
        case (None, n) => {
          smallestIndex = Some(i)
        }
        case (Some(j), n) if lists(j).x > n.x => {
          smallestIndex = Some(i)
        }
        case _ => ()
      }
    }

    smallestIndex
  }
}

val one = createLinkedList(List(1, 4, 5))

val two = createLinkedList(List(1, 3, 4))

val three = createLinkedList(List(2, 6))

val arr = Array(one, two, three)

val merged = mergeKLists(arr)

println("done")

traverseAndLog(merged)

def traverseAndLog(hd: ListNode): Unit = {
  if (hd == null) {
    ()
  } else {
    println(hd.x)
    traverseAndLog(hd.next)
  }
}

def createLinkedList(vals: List[Int]): ListNode = {
  val dummy                                    = ListNode(0)
  def go(head: ListNode, arr: List[Int]): Unit = {
    arr match {
      case hd :: rest => {
        val newVal = ListNode(hd)
        head.next = newVal
        go(newVal, rest)
      }
      case Nil => ()
    }

  }
  go(dummy, vals)
  dummy.next
}

// Welll, my first harrd, I think I just need ot make this ah eap.
