/*
                                   701. Insert into a Binary Search Tree (Medium level on LeetCode)

You are given the root node of a binary search tree (BST) and a value to insert into the tree. Return the root node of the BST after the insertion. It is guaranteed that the new value does not exist in the original BST.

Notice that there may exist multiple valid ways for the insertion, as long as the tree remains a BST after insertion. You can return any of them.

 

Example 1:


Input: root = [4,2,7,1,3], val = 5
Output: [4,2,7,1,3,5]
Explanation: Another accepted tree is:

Example 2:

Input: root = [40,20,60,10,30,50,70], val = 25
Output: [40,20,60,10,30,50,70,null,null,25]
Example 3:

Input: root = [4,2,7,1,3,null,null,null,null,null,null], val = 5
Output: [4,2,7,1,3,5]
 

Constraints:

The number of nodes in the tree will be in the range [0, 104].
-108 <= Node.val <= 108
All the values Node.val are unique.
-108 <= val <= 108
It's guaranteed that val does not exist in the original BST.
 */

class Solution {
    public TreeNode insertIntoBST(TreeNode root, int val) {
        TreeNode node = new TreeNode(val);

        if(root == null){
            return node;
        }
        TreeNode prev = null,
        curr = root;

        while(curr!= null){
            if( val < curr.val){
                // Left side 
                prev = curr;
                curr = curr.left;
                if(curr == null){
                prev.left = node;
                return root;
             }

            }else{
                prev = curr;
                curr = curr.right;
                if(curr == null){
                prev.right = node;
                return root;
                }
            }
        }
    
       return root;
    
   }

}



// Time Complexity = o(H)
// Space Complexity = o(1)




// Recursive Method 
class Solution {
public void insertIntoBSTHelper(TreeNode root, int val) {
    if(val < root.val){
        // Left side 
        if(root.left == null){
            root.left = new TreeNode(val);
            return;
        }else{
             insertIntoBSTHelper(root.left,val); 
        }
    }else{
        if(root.right == null){
            root.right = new TreeNode(val);
            return;
        }else{
             insertIntoBSTHelper(root.right,val);
        }
    }
}
    public TreeNode insertIntoBST(TreeNode root, int val) {
        if(root == null){
            return new TreeNode(val);
        }

       insertIntoBSTHelper( root,val); 
       return root;
    }
}
// Time Complexity = o(H)
// Space Complexity = o(H)