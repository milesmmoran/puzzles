import scala.collection.mutable.ListBuffer
def productExceptSelf(nums: Array[Int]): Array[Int] = {
  var left  = ListBuffer.empty[Int]
  var right = ListBuffer.empty[Int]
  var l     = 1;
  var r     = 1;
  for (i <- 0 to nums.length - 1) {
    var numl = nums(i)
    var numr = nums(nums.length - 1 - i)
    l *= numl
    left.append(l)
    r *= numr
    right.prepend(r)
  }

  var b = ListBuffer.empty[Int]
  for (i <- 0 to nums.length - 1) {
    val l = if i != 0 then left(i - 1) else 1
    val r = if i != nums.length - 1 then right(i + 1) else 1
    b.append(l * r)
  }

  b.toArray
}

val res = productExceptSelf(Array(1, 2, 3, 4))

// Input: nums = [1,2,3,4]
// Output: [24,12,8,6]

// Running out of space. Really just need to use a single array. Not sure how. We could likely reuse one of the left/rights for the resutl. IDK
