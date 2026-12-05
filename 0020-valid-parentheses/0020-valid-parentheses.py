class Solution:
    def isValid(self, s: str) -> bool:
        stack = []
        close_to_open = {")": "(", "]": "[", "}": "{"}

        for char in s:
            if char in close_to_open:
                # Check if stack is non-empty and top matches the expected opening bracket
                if stack and stack[-1] == close_to_open[char]:
                    stack.pop()
                else:
                    return False
            else:
                # Push opening brackets onto the stack
                stack.append(char)

        # Valid only if no unclosed opening brackets remain
        return len(stack) == 0
