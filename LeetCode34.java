/*
               34. Find First and Last Position of Element in Sorted Array(midium level)
               
Given an array of integers nums sorted in non-decreasing order, find the starting and ending position of a given target value.

If target is not found in the array, return [-1, -1].

You must write an algorithm with O(log n) runtime complexity.

 

Example 1:

Input: nums = [5,7,7,8,8,10], target = 8
Output: [3,4]
Example 2:

Input: nums = [5,7,7,8,8,10], target = 6
Output: [-1,-1]
Example 3:

Input: nums = [], target = 0
Output: [-1,-1]
 */
class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first = findFirst(nums,target);
        int last = findLast(nums,target);

        return new int[]{first,last};
        
    }
    public int findFirst(int[]nums,int target){
        int low = 0,high = nums.length-1;
        int ans =  -1;

        while(low <= high){
            int mid = low + (high -low)/2;
            if(nums[mid] == target){
                ans =mid;
                high = mid -1;
            }
            else if(nums[mid] < target){
                low = mid +1;
            }
            else{
                high = mid -1;
            }
        }
        return ans;
    }
    public int findLast(int[]nums,int target){
        int low = 0,high = nums.length-1;
        int ans = -1;
    
      while(low <= high ){
        int mid = low + (high-low)/2;

        if(nums[mid] == target){
            ans = mid;
            low = mid +1;
        }
        else if (nums[mid] < target){
            low = mid +1;

        }
        else{
            high = mid -1;
        }
      }
      return ans;
    }
}
// Time complexity = O(logN)
// Space complexity = O(logN)