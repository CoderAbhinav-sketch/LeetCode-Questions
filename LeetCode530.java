/*

                              530. Minimum Absolute Difference in BST(Easy level)

Given the root of a Binary Search Tree (BST), return the minimum absolute difference between the values of any two different nodes in the tree.

 

Example 1:


Input: root = [4,2,6,1,3]
Output: 1
Example 2:


Input: root = [1,0,48,null,null,12,49]
Output: 1
 

Constraints:

The number of nodes in the tree is in the range [2, 104].
0 <= Node.val <= 105 */


class Solution {
    int prev = -1;
    int min = Integer.MAX_VALUE;
    public int getMinimumDifference(TreeNode root) {
        // recursive call
        inorder(root);
        return min;
    }

    void inorder(TreeNode root){
        // root == null
        if(root == null){
            return;
        }
        //Inorder traversal to sorted tree
        inorder(root.left);
        // Find min distance 
        if(prev!= -1){
            min = Math.min(min,root.val - prev);
        }

        // prev shift to next step 
        prev = root.val;
        // Right traversal 
        inorder(root.right);
    }
}

// Time Complexity = O(N)
// Space Complexity = O(H)