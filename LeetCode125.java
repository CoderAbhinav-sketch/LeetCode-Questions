/*  
                                 125. Valid Palindrome
Example 1:

Input: s = "A man, a plan, a canal: Panama"
Output: true
Explanation: "amanaplanacanalpanama" is a palindrome.
Example 2:

Input: s = "race a car"
Output: false
Explanation: "raceacar" is not a palindrome.
Example 3:

Input: s = " "
Output: true
Explanation: s is an empty string "" after removing non-alphanumeric characters.
Since an empty string reads the same forward and backward, it is a palindrome.
 */


class Solution {
    public boolean isAlphaNumericCharacter(char c){
        return (c >= 'a' && c<= 'z')||
                (c >= 'A' && c<= 'Z')||
                (c >= '0' && c<= '9');
    }
    public boolean isPalindrome(String s) {
        int i =0;
        int j = s.length()-1;

        while(i <j){
            char c1 = s.charAt(i);
            char c2 = s.charAt(j);

            if(!isAlphaNumericCharacter(c1)){
                i++;
                continue;
            }
            if(!isAlphaNumericCharacter(c2)){
                j--;
                continue;
            }

            if(Character.toLowerCase(c1) != Character.toLowerCase(c2)){
                return false;
            }
            i++;
            j--;
        }

        return true;

    }
}
// Time complexity = o(n);
// Space Complexity = o(1);