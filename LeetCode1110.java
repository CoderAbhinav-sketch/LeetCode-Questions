
/*
                             1110. Delete Nodes And Return Forest(Medium Lvl)

Given the root of a binary tree, each node in the tree has a distinct value.

After deleting all nodes with a value in to_delete, we are left with a forest (a disjoint union of trees).

Return the roots of the trees in the remaining forest. You may return the result in any order.

 

Example 1:


Input: root = [1,2,3,4,5,6,7], to_delete = [3,5]
Output: [[1,2,null,4],[6],[7]]
Example 2:

Input: root = [1,2,4,null,3], to_delete = [3]
Output: [[1,2,4]]
 

Constraints:

The number of nodes in the given tree is at most 1000.
Each node has a distinct value between 1 and 1000.
to_delete.length <= 1000
to_delete contains distinct values between 1 and 1000. */



class Solution {
    List<TreeNode> ans = new ArrayList<>();// Store final answer to after deleted node 
    Set<Integer> set = new HashSet<>();// store deleted node in set

    public List<TreeNode> delNodes(TreeNode root, int[] to_delete) {
        
        for(int x :to_delete){
            set.add(x);// Add deleted node in set
        }

        dfs(root,true);
        return ans;
    }

    private TreeNode dfs(TreeNode node , boolean isRoot){
        // Base Condition 
        if(node == null){
            return null;
        }

        boolean deleted = set.contains(node.val); // Check karega curr node delete hoga ya nahi

        if(isRoot && !deleted){ // Agar node delete nhi ho raha hai to ans mai add kardo
            ans.add(node);
        }

        // recusive call
        node.left = dfs(node.left , deleted);
        node.right = dfs(node.right,deleted);

        return deleted ? null : node;
    }
}
// Time Complexity = O(N+M)
// Space Complexity = O(N+M)