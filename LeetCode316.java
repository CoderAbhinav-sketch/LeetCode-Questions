/*
        316. Remove Duplicate Letters (Medium lvl on LeetCode )
Hint
Given a string s, remove duplicate letters so that every letter appears once and only once. The relative order of the letters that were not removed must be preserved. You must make sure your result is the smallest in lexicographical order among all possible results.

 

Example 1:

Input: s = "bcabc"
Output: "abc"
Example 2:

Input: s = "cbacdcbc"
Output: "acdb"
 

Constraints:

1 <= s.length <= 104
s consists of lowercase English letters.
 */
class Solution {
    public String removeDuplicateLetters(String s) {
        int[]freq = new int[26];
        boolean[]visited = new boolean[26];

        // Count frequency 
        for(char ch : s.toCharArray()){
            freq[ch -'a']++;
        }
        // Stack Create 
        Stack<Character> st = new Stack<>();
        for (char ch  : s.toCharArray()){
            freq[ch - 'a']--;

            // Already present hai

            if(visited[ch -'a']){
                continue;
            }

            // Manintain lexoGraphicaly smallest oreder 

    while(!st.isEmpty() && st.peek() > ch && freq[st.peek() -'a'] >0) {
        char removed = st.pop();
        visited[removed -'a'] = false;

            }
            st.push(ch);
            visited[ch -'a'] = true;
        }

        StringBuilder ans = new  StringBuilder();
        for(char ch : st) {
            ans.append(ch);
        }

        return ans.toString();
    }
}
// Time Complexity = o(n)
// Space Complexity = o(1)
// Pattern ----> Monotonic Stack Pattern 