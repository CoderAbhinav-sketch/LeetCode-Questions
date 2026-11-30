/*
    
            1019. Next Greater Node In Linked List (Midium Level)



You are given the head of a linked list with n nodes.

For each node in the list, find the value of the next greater node. That is, for each node, find the value of the first node that is next to it and has a strictly larger value than it.

Return an integer array answer where answer[i] is the value of the next greater node of the ith node (1-indexed). If the ith node does not have a next greater node, set answer[i] = 0.

 

Example 1:


Input: head = [2,1,5]
Output: [5,5,0]
Example 2:


Input: head = [2,7,4,3,5]
Output: [7,0,5,5,0]


                   This Question are solved By MonotonicStack pattern
 
*/

class Solution {
    public int[] nextLargerNodes(ListNode head) {
        // LL convert int array
        List<Integer> list = new ArrayList<>();
        ListNode temp = head;
        while(temp!= null){
            list.add(temp.val);
            temp = temp.next;
        }
        // Calculate length
        int n = list.size();
        // Create ans array
        int[]ans = new int[n];

        // create stack
       Deque<Integer> st = new ArrayDeque<>();

       // Travel 
        for(int i =0;i<n;i++){
            while(!st.isEmpty() && list.get(i) > list.get(st.peek())){// list.get(i) = current value,  list.get(st.peek()) are top ele
                int prevD = st.pop();// index are store 
                ans[prevD] = list.get(i);// current val store 
            }

            st.push(i);
        }
        return ans;
    }
}

// Time Complexity = O(N)
// Space Complexity= O(N)