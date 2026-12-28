/*

                                      101. Symmetric Tree (Easy lvl)

Given the root of a binary tree, check whether it is a mirror of itself (i.e., symmetric around its center).

 

Example 1:


Input: root = [1,2,2,3,4,4,3]
Output: true
Example 2:


Input: root = [1,2,2,null,3,null,3]
Output: false
 

Constraints:

The number of nodes in the tree is in the range [1, 1000].
-100 <= Node.val <= 100 */

class Solution {
    public boolean check(TreeNode l,TreeNode r){
        if(l == null && r == null){
            return true;
        }
        if(l == null || r == null){
            return false;
        }

        if(l.val == r.val  && check(l.left ,r.right) && check(l.right, r.left)){
             return true;
        }
        
        return false;
    }
    public boolean isSymmetric(TreeNode root) {

        if(root == null){
            return true;
        }
       return  check(root.left,root.right);
    }
}
// T.C = o(n)
// S.C = o(n)