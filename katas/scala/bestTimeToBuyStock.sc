object Solution {
  def maxProfit(prices: Array[Int]): Int = {
    val (x, _) = prices.foldLeft((Int.MaxValue, Int.MinValue))(
      { (acc, todaysPrice) =>

        val (minPrice, maxProfit) = acc
        val todaysProfit          = todaysPrice - minPrice
        () match {
          case _ if todaysPrice < minPrice => (todaysPrice, todaysProfit)
          case _                           => (minPrice, maxProfit)
        }
      }
    )
    x

  }
}

val prices = Array(1, 2, 3, 4, 5)

val solved = Solution.maxProfit(prices)

println(solved)

// revisit this.

// I think we just iterate through, keeping track of:
// min price,
// max profit

// when we encoutner max profit, min price is set to todays price
// and max profit is reset
