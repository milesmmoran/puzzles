from typing import List


class Solution:
    def maxProfit2(self, prices: List[int]) -> int:
        profit = 0
        for i in range(len(prices)):
            for j in range(i + 1, len(prices)):
                profit = max(profit, prices[j] - prices[i])
        return profit

    def maxProfit(self, prices: List[int]) -> int:
        # I never found this intuitive.
        # Iterate through, first thought is you need to persist: max profit and the min value of that day

        min = prices[0]
        profit = 0

        for p in prices:
            if p < min:
                min = p
            else:
                if p - min > profit:
                    profit = p - min
        return profit


s = Solution()
print(s.maxProfit([7, 2, 1, 3, 6, 4]))


# prices = [7, 2, 1, 3, 6, 4]  → 5  (buy at 1, sell at 6)
# min = 7, profit = 0
# min 2, profit 0,
# min 1, profit 4
# min 1, profit 4,
# min 1, profit 5,
# min 1, profit 5
# prices = [7, 6, 4, 3, 1]     → 0  (prices only go down)
