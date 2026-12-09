
/*
                
                  8. String to Integer (atoi) (Medium level )

Implement the myAtoi(string s) function, which converts a string to a 32-bit signed integer.

The algorithm for myAtoi(string s) is as follows:

Whitespace: Ignore any leading whitespace (" ").
Signedness: Determine the sign by checking if the next character is '-' or '+', assuming positivity if neither present.
Conversion: Read the integer by skipping leading zeros until a non-digit character is encountered or the end of the string is reached. If no digits were read, then the result is 0.
Rounding: If the integer is out of the 32-bit signed integer range [-231, 231 - 1], then round the integer to remain in the range. Specifically, integers less than -231 should be rounded to -231, and integers greater than 231 - 1 should be rounded to 231 - 1.
Return the integer as the final result.

Note:​​​​​​​ You must not use any built-in library function that converts a string to a number (for example, atoi, stoi, Integer.parseInt, int(), parseInt, Number()). Perform the conversion manually.
 */

class Solution {
    public int myAtoi(String s) {
        
        int i = 0;
        int n = s.length();
        int sign = 1;
        long result = 0;

        // Ignore spaces
        while (i < n && s.charAt(i) == ' ') {
            i++;
        }

        // Check sign
        if (i < n && (s.charAt(i) == '+' || s.charAt(i) == '-')) {
            sign = (s.charAt(i) == '-') ? -1 : 1;
            i++;
        }

        // Convert digits
        long limit = (sign == 1)
                     ? Integer.MAX_VALUE
                     : 2147483648L;

        while (i < n && s.charAt(i) >= '0'
                     && s.charAt(i) <= '9') {

            int digit = s.charAt(i) - '0';

            // Check overflow BEFORE calculation
            if (result > limit / 10 ||
                (result == limit / 10 && digit > limit % 10)) {

                return (sign == 1)
                       ? Integer.MAX_VALUE
                       : Integer.MIN_VALUE;
            }

            result = result * 10 + digit;
            i++;
        }

        return (int)(sign * result);
    }

}
// Time Complexity = o(n)
// Space Complexity = o(1)