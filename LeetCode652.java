/*
                          652. Find Duplicate Subtrees (Medium lvl)

Given the root of a binary tree, return all duplicate subtrees.

For each kind of duplicate subtrees, you only need to return the root node of any one of them.

Two trees are duplicate if they have the same structure with the same node values.

 

Example 1:


Input: root = [1,2,3,4,null,2,4,null,null,4]
Output: [[2,4],[4]]
Example 2:


Input: root = [2,1,1]
Output: [[1]]
Example 3:


Input: root = [2,2,2,3,null,3,null]
Output: [[2,3],[3]]
 

Constraints:

The number of the nodes in the tree will be in the range [1, 5000]
-200 <= Node.val <= 200 */

// Aprroch (DFS + HashMap + postOrder Traversal)

class Solution {
    Map<String,Integer> map = new HashMap<>();
    List<TreeNode> ans = new ArrayList<>();
    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        dfs(root);
        return ans;
    }

    private String dfs(TreeNode root){
        if(root == null){
            return "#";
        }

            String left = dfs(root.left);
            String right = dfs(root.right);

            String key  = root.val + "," + left + "," + right ;

            map.put(key , map.getOrDefault(key ,0)+ 1);

            if(map.get(key) == 2){
                ans.add(root);
            }
        
        return key;
    }
}
// Time Complexity = o(n2)
// Space Complexity = o(n2)



// Approch DFS + HashMap + (Integer id)


class Solution {
      Map<String,Integer> map = new HashMap<>();
       Map<Integer,Integer> count = new HashMap<>();
    List<TreeNode> ans = new ArrayList<>();
     
     int id = 1;

    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        dfs(root);
        return ans;
    }

    private int dfs(TreeNode root){
        if(root == null){
            return 0;
        }

        int left = dfs(root.left);
        int  right = dfs (root.right);

        String key = root.val + "," + left + "," + right;

        int curr = map.computeIfAbsent(key ,k -> id++);

        count.put(curr,count.getOrDefault(curr ,0) + 1);

        if(count.get(curr) == 2){
            ans.add(root);
        }

        return curr;
    }
}
// Time Complexity = O(n);
// Space Complexity = O(n);