/*
                   1544. Make The String Great (Easy level )
Given a string s of lower and upper case English letters.

A good string is a string which doesn't have two adjacent characters s[i] and s[i + 1] where:

0 <= i <= s.length - 2
s[i] is a lower-case letter and s[i + 1] is the same letter but in upper-case or vice-versa.
To make the string good, you can choose two adjacent characters that make the string bad and remove them. You can keep doing this until the string becomes good.

Return the string after making it good. The answer is guaranteed to be unique under the given constraints.

Notice that an empty string is also good.

 

Example 1:

Input: s = "leEeetcode"
Output: "leetcode"
Explanation: In the first step, either you choose i = 1 or i = 2, both will result "leEeetcode" to be reduced to "leetcode".
Example 2:

Input: s = "abBAcC"
Output: ""
Explanation: We have many possible scenarios, and all lead to the same answer. For example:
"abBAcC" --> "aAcC" --> "cC" --> ""
"abBAcC" --> "abBA" --> "aA" --> ""
Example 3:

Input: s = "s"
Output: "s" */

// Using StrinBuilder by solved this Problem 

class Solution {
    public String makeGood(String s) {
    // Create String Buldier 
    StringBuilder ans = new StringBuilder();
    for(char ch : s.toCharArray()){
        int len = ans.length();

        if(len > 0 && Math.abs(ans.charAt(len-1) -ch ) == 32){
            // Matching Absoulute value with 32 diffrence 
            ans.deleteCharAt(len-1);
        }else{
            ans.append(ch);
        }
    }
    return ans.toString();
    }
}
//  T.c = O(N)
//S.c = O(N)


// Using Stack pattern Solved by this Problem 


class Solution {
    public String makeGood(String s) {
        // Using Stack ans solve this problem 
     // Create Stack 
     Deque<Character> st = new ArrayDeque<>();
       for(char ch : s.toCharArray()){
         if(!st.isEmpty() && Math.abs(st.peek() - ch ) == 32){
            // Matching diffrence 32 == 32 
            // pop top element
            st.pop();
         }else{
            st.push(ch);
          }
        }
        String ans = new String();
        while(!st.isEmpty()){
           ans = st.pop() + ans; 
        }
        return ans;
    }
}