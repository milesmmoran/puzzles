from typing import Dict, List


class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        lookup: Dict[int, int] = {}

        for i, n in enumerate(nums):
            l = lookup.get(n)
            if l is not None:
                return [l, i]
            d = target - n
            lookup[d] = i

        return []


s = Solution()
print(s.twoSum([2, 7, 11, 15], 9))
