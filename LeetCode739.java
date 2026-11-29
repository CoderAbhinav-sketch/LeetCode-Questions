/*
               739. Daily Temperatures (Mid Level)


Given an array of integers temperatures represents the daily temperatures, return an array answer such that answer[i] is the number of days you have to wait after the ith day to get a warmer temperature. If there is no future day for which this is possible, keep answer[i] == 0 instead.

 

Example 1:

Input: temperatures = [73,74,75,71,69,72,76,73]
Output: [1,1,4,2,1,1,0,0]
Example 2:

Input: temperatures = [30,40,50,60]
Output: [1,1,1,0]
Example 3:

Input: temperatures = [30,60,90]
Output: [1,1,0]
  
     ** Brute force approch 
 */
class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[]ans = new int[n];
        for(int i =0 ;i<n;i++){
            for(int j =i+1;j<n;j++){
                if(temperatures[j] > temperatures[i]){
                    int days = j-i;
                    ans[i] = days;
                    break;
                }
            }
        }
        return ans;
    }
}
// T.C = (N2)
// Optimal solution (Using stack & Monotonic Stack)
class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[]ans = new int[n];
      Deque<Integer> st = new ArrayDeque<>();
       for(int i =0;i<n;i++){
       while(!st.isEmpty() && temperatures[i] > temperatures[st.peek()]){
       int prevDay = st.pop();
      ans[prevDay] = i-prevDay;
        }
        st.push(i);
        }

        return ans;
    }
}
// Time Complexity O(N);
// Space Complexity O(N);