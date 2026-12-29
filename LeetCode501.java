/*

                                501. Find Mode in Binary Search Tree(Easy Level)

Given the root of a binary search tree (BST) with duplicates, return all the mode(s) (i.e., the most frequently occurred element) in it.

If the tree has more than one mode, return them in any order.

Assume a BST is defined as follows:

The left subtree of a node contains only nodes with keys less than or equal to the node's key.
The right subtree of a node contains only nodes with keys greater than or equal to the node's key.
Both the left and right subtrees must also be binary search trees.
 

Example 1:


Input: root = [1,null,2,2]
Output: [2]
Example 2:

Input: root = [0]
Output: [0]
 

Constraints:

The number of nodes in the tree is in the range [1, 104].
-105 <= Node.val <= 105 */



class Solution {
    int prev = 0;
    int count = 0;
    int maxCount = 0;
    List<Integer> ans = new ArrayList<>();
    public int[] findMode(TreeNode root) {
        // Recursive call
        inorder(root);

        // result to add ans value
        int[]result = new int[ans.size()];
        // Traversal 
        for(int i =0;i<ans.size();i++){
            result[i] = ans.get(i);
        }
        return result;
    }

    // Recursion technique 
    void inorder(TreeNode root){
        // Inorder traversal 
        if(root == null){
            return;
        }
        // Step 1 leftSubTree
        inorder(root.left);

        // Step 2 Count Calculate 
        if(count == 0 || root.val != prev){
            count = 1;
        }else{
            count++;
        }
        // Step 3 MaxCount update 
        if(count > maxCount){
            maxCount = count;
            ans.clear();// purani value hata diya 
            ans.add(root.val); // new Value add
        }else if(count == maxCount){
            ans.add(root.val);
        }
        // Step 4 prev Update
        prev = root.val;
        // Step 5  right Subtree
        inorder(root.right);
    }
}
// Time Complexity = O(N)
// Space Complexity = O(H)