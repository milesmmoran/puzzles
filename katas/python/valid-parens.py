# stack problem, for each opening bracket, we add it to stack, each closing bracket must have the corrospondong one to close. if length is not 0 at end, throw
from typing import Dict


class Solution:
    def isValid(self, s: str) -> bool:
        close_map: Dict[str, str] = {")": "(", "]": "[", "}": "{"}
        open_set = {"(", "{", "["}
        stack = []
        for char in s:
            if char in open_set:
                stack.append(char)
            else:
                x = close_map.get(char)
                if x is not None:
                    if len(stack) == 0:
                        return False

                    hd = stack.pop()
                    if x != hd:
                        return False
        return len(stack) == 0


s = Solution()
print(s.isValid(")"))
