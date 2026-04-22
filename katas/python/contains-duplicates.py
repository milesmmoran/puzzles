# stack problem, for each opening bracket, we add it to stack, each closing bracket must have the corrospondong one to close. if length is not 0 at end, throw
from typing import List


class Solution:
    def containsDuplicate(self, nums: List[int]) -> bool:
        m: set[int] = set()
        for n in nums:
            if n in m:
                return True
            m.add(n)

        return False


s = Solution()
print(s.containsDuplicate([1, 2, 3]))
