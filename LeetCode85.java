/*
                       85. Maximal Rectangle (Hard level on leetCode )

Given a rows x cols binary matrix filled with 0's and 1's, find the largest rectangle containing only 1's and return its area.

 

Example 1:


Input: matrix = [["1","0","1","0","0"],["1","0","1","1","1"],["1","1","1","1","1"],["1","0","0","1","0"]]
Output: 6
Explanation: The maximal rectangle is shown in the above picture.
Example 2:

Input: matrix = [["0"]]
Output: 0
Example 3:

Input: matrix = [["1"]]
Output: 1
 

Constraints:

rows == matrix.length
cols == matrix[i].length
1 <= rows, cols <= 200
matrix[i][j] is '0' or '1'. */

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
    public int maximalRectangle(char[][] matrix) {
        
        if(matrix.length == 0){
            return 0;
        }
        // Find the no oF columns in row 
        int[]heights = new int[matrix[0].length];
        int largest = 0;

        for(int i =0;i< matrix.length;i++){
            for(int j = 0;j< matrix[i].length;j++){
                int val = matrix[i][j] -'0';
                if(val == 0){
                    heights[j] = 0;
                }else{
                    heights[j] += val;
                }
            }
            int maxArea = largestRectangleArea(heights);
            if(largest < maxArea){
                largest = maxArea;
            }
        }
        return largest; 
    }
}
// Time Complexity = o(m*n);