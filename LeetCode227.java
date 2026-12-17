
/*
                        227. Basic Calculator II (Medium level )

Given a string s which represents an expression, evaluate this expression and return its value. 

The integer division should truncate toward zero.

You may assume that the given expression is always valid. All intermediate results will be in the range of [-231, 231 - 1].

Note: You are not allowed to use any built-in function which evaluates strings as mathematical expressions, such as eval().

 

Example 1:

Input: s = "3+2*2"
Output: 7
Example 2:

Input: s = " 3/2 "
Output: 1
Example 3:

Input: s = " 3+5 / 2 "
Output: 5
 

Constraints:

1 <= s.length <= 3 * 105
s consists of integers and operators ('+', '-', '*', '/') separated by some number of spaces.
s represents a valid expression.
All the integers in the expression are non-negative integers in the range [0, 231 - 1].
The answer is guaranteed to fit in a 32-bit integer. */

import java.util.Stack;

class Solution {
    public int calculate(String s) {

        int n = s.length();
        int sum = 0;
        int num = 0;

        char sign = '+';

        // Stack Create
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < n; i++) {

            char ch = s.charAt(i);

            // Number conversion
            if (ch >= '0' && ch <= '9') {

                num = 0;

                while (i < n && s.charAt(i) >= '0' && s.charAt(i) <= '9') {

                    num = num * 10 + (s.charAt(i) - '0');
                    i++;
                }
                i--;
            }

            // Operator calculation
            if ((ch < '0' || ch > '9') && ch != ' ' || i == n - 1) {

                if (sign == '+') {
                    st.push(num);
                }
                else if (sign == '-') {
                    st.push(-num);
                }
                else if (sign == '*') {
                    st.push(st.pop() * num);
                }
                else if (sign == '/') {
                    st.push(st.pop() / num);
                }

                sign = ch;
                num = 0;
            }
        }

        // Final Sum
        while (!st.isEmpty()) {
            sum += st.pop();
        }

        return sum;
    }
}

// Time Complexity =o(n);
// Space Complexity =o(n);