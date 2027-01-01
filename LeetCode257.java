/*

                            257. Binary Tree Paths (Easy Lvl)

You are given the root of a binary tree.

Return all root-to-leaf paths in any order.

A leaf is a node with no children.

 

Example 1:


Input: root = [1,2,3,null,5]
Output: ["1->2->5","1->3"]
Example 2:

Input: root = [1]
Output: ["1"]
 

Constraints:

The number of nodes in the tree is in the range [1, 100]. */

class Solution {
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> ans = new ArrayList<>();
        dfs(root,"",ans);
        return ans;
        
    }

    private void dfs(TreeNode root,String path,List<String> ans){
        if(root == null){
            return;
        }
        path+= root.val;

        // If leaf Node 
        if(root.left == null && root.right == null){
            ans.add(path);
        }
        path+= "->";

        dfs(root.left,path,ans);
        dfs(root.right,path,ans);

    }
}
/*
Time Complexity = O(N²)
Space Complexity = O(N²)
 */