/*
                   144. Binary Tree Preorder Traversal (Easy Lvl)


Given the root of a binary tree, return the preorder traversal of its nodes' values.

 

Example 1:

Input: root = [1,null,2,3]

Output: [1,2,3]

Explanation:



Example 2:

Input: root = [1,2,3,4,5,null,8,null,null,6,7,9]

Output: [1,2,4,5,6,7,3,8,9]

Explanation:



Example 3:

Input: root = []

Output: []

Example 4:

Input: root = [1]

Output: [1]

 

Constraints:

The number of nodes in the tree is in the range [0, 100].
-100 <= Node.val <= 100 */


class Solution {
    public void PostOrder(TreeNode root , List<Integer>ans){
        if(root == null){
            return;
        }

        // NLR
        ans.add(root.val);
        //L
        PostOrder(root.left,ans);
        // R
        PostOrder(root.right,ans);

    }
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> ans  = new ArrayList<>();
            PostOrder(root,ans);
            return ans;
    }
}

// Time Complexity = o(n)
// Space Complexity = o(n)