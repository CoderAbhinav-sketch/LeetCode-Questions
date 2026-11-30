/*
          402. Remove K Digits (Medium level )
Given string num representing a non-negative integer num, and an integer k, return the smallest possible integer after removing k digits from num.

 

Example 1:

Input: num = "1432219", k = 3
Output: "1219"
Explanation: Remove the three digits 4, 3, and 2 to form the new number 1219 which is the smallest.
Example 2:

Input: num = "10200", k = 1
Output: "200"
Explanation: Remove the leading 1 and the number is 200. Note that the output must not contain leading zeroes.
Example 3:

Input: num = "10", k = 2
Output: "0"
Explanation: Remove all the digits from the number and it is left with nothing which is 0.
    
      This problem are Solved by Monotonic Pattern 
 */

class Solution {
    public String removeKdigits(String num, int k) {
        Deque<Character> st = new ArrayDeque<>();

        // Monotonic Approch 
        for(char ch : num.toCharArray()){
            // condition 
            while(!st.isEmpty() && k >0 && st.peek() > ch){
                st.pop();
                k--;
            }
            // Insert 
            st.push(ch);
        }

        // Case 2 logic if k has pending 
        while(k >0 && !st.isEmpty()){
            st.pop();
            k--;
        }
        // case 3 string mai ans store --> reverse --> leading zero 
        StringBuilder ans = new StringBuilder();
        while(!st.isEmpty()){
           ans.append(st.peek());
            st.pop();
        }
        // reverse 
        ans.reverse();

        // leading zeros 
        int index = 0;
        while(index < ans.length() && ans.charAt(index) == '0'){
            index++;
        }

        // case 4 valid or empty 
        String result = ans.substring(index);
        if(result.length() == 0){
            return "0";
        }else {
            return result;
        }
    }
}

// Time Complexity = O(N)
// Space Complexity = O(N)
