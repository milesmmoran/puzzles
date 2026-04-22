class Solution:
    def addStrings(self, num1: str, num2: str) -> str:
        n = max(len(num1), len(num2))
        num1 = num1.zfill(n)
        num2 = num2.zfill(n)

        for i in range(0, n):
            print(i)

        return "a"


s = Solution()
s.addStrings("9876", "12345")


# Cannot convert directly, which makes me think we just need to act as if we are adding by hand?
# Iterate right -> left

# trim leading 0s
# longer number on top?
# iterate through each index, adding, remainder is stored, added to next.
# length
