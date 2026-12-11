/*

                         84. Largest Rectangle in Histogram (Hard Level on LeetCode )



Given an array of integers heights representing the histogram's bar height where the width of each bar is 1, return the area of the largest rectangle in the histogram.

 

Example 1:


Input: heights = [2,1,5,6,2,3]
Output: 10
Explanation: The above is a histogram where width of each bar is 1.
The largest rectangle is shown in the red area, which has an area = 10 units.
Example 2:


Input: heights = [2,4]
Output: 4 */
  

  // This problem are solved by Monotonic Stack Pattern



class Solution {

public static void  findPrevSmallerIndex(int[]arr,int []prev){
    // Stack create 
    Deque<Integer> st = new ArrayDeque<>();
    int n = arr.length;
    // left to right
    for(int i =0;i<n;i++){
        int currIndex = i;

        while(!st.isEmpty() && arr[st.peek()] >= arr[currIndex]){
            st.pop();// Useless element pop()
        }
        if(st.isEmpty()){
            prev[i] = -1;
        }
        else{
            prev[i] = st.peek();
        }

        st.push(currIndex);
    }
    
}
public static void  findNextSmallerIndex(int[]arr,int []next){
    // Stack create 
    Deque<Integer> st = new ArrayDeque<>();
    int n = arr.length;
    // right to left 
    for(int i = n-1;i>=0;i--){
        int currIndex = i;

        while(!st.isEmpty() && arr[st.peek()] >= arr[currIndex]){
            st.pop();// Useless element pop()
        }
        if(st.isEmpty()){
            next[i] = n;
        }
        else{
            next[i] = st.peek();
        }

        st.push(currIndex);
    }
    
}

    public int largestRectangleArea(int[] arr) {

    // Two array create for index 
   int[] prev = new int[arr.length];
   int[] next = new int[arr.length];

   findPrevSmallerIndex(arr,prev);
   findNextSmallerIndex(arr,next);
   // MaxArea 
   int maxArea = -1;
   for(int i =0;i<arr.length;i++){
   int height = arr[i];
   int width = next[i] - prev[i] -1;
   int area = height * width;
   maxArea = Math.max(maxArea , area);
   }
   return maxArea;
    }
}
// Time Complexity = o(N)
// Space Complexity = o(N)