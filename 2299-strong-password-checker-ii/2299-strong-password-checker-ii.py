class Solution:
    def strongPasswordCheckerII(self, password: str) -> bool:
        # 1. Check minimum length
        if len(password) < 8:
            return False

        special_chars = set("!@#$%^&*()-+")
        has_lower = has_upper = has_digit = has_special = False

        for i, char in enumerate(password):
            # 6. Check for identical adjacent characters
            if i > 0 and char == password[i - 1]:
                return False

            # 2-5. Track required character types
            if char.islower():
                has_lower = True
            elif char.isupper():
                has_upper = True
            elif char.isdigit():
                has_digit = True
            elif char in special_chars:
                has_special = True

        return has_lower and has_upper and has_digit and has_special
