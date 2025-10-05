object Solution {
  def maxProfit(prices: Array[Int]): Int = {
    val (_, maxProfit) = prices.foldLeft((Int.MaxValue, 0))(
      { (acc, todaysPrice) =>
        val (minPrice, maxProfit) = acc
        val todaysProfit          = todaysPrice - minPrice
        () match {
          case _ if todaysPrice < minPrice   => (todaysPrice, maxProfit)
          case _ if todaysProfit > maxProfit => (minPrice, todaysProfit)
          case _                             => (minPrice, maxProfit)
        }
      }
    )
    // this tripped me up a little
    maxProfit
  }
}

val case1   = Array(7, 1, 5, 3, 6, 4)
val solved1 = Solution.maxProfit(case1)

assert(solved1 == 5)

val case2   = Array(7, 6, 4, 3, 1)
val solved2 = Solution.maxProfit(case2)

assert(solved2 == 0)

// revisit this.

// I think we just iterate through, keeping track of:
// min price,
// max profit

// when we encoutner max profit, min price is set to todays price
// and max profit is reset
