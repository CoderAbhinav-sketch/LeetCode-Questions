
/*
                           100. Same Tree (Easy lvl)

Given the roots of two binary trees p and q, write a function to check if they are the same or not.

Two binary trees are considered the same if they are structurally identical, and the nodes have the same value.

 

Example 1:


Input: p = [1,2,3], q = [1,2,3]
Output: true
Example 2:


Input: p = [1,2], q = [1,null,2]
Output: false
Example 3:


Input: p = [1,2,1], q = [1,1,2]
Output: false
 

Constraints:

The number of nodes in both trees is in the range [0, 100].
-104 <= Node.val <= 104 */



class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if(p == null && q == null){
            return true;
        }

        if(p == null || q == null){
            return false;
        }

        if(p.val != q.val){
            return false;
             }

        return isSameTree(p.left,q.left)&& isSameTree(p.right,q.right);
    }
}
// Time Complexity = o(n)
// Spave Complexity = o(H)



// Approch --> 2 (BFS using queue)

class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        Queue<TreeNode> que = new LinkedList<>();

        que.offer(p);
        que.offer(q);

        while(!que.isEmpty()){
            TreeNode  a = que.poll();
            TreeNode  b = que.poll();

            if(a == null && b == null){
                continue;
            }

            if (a == null || b == null){
                return false;
            }
            if(a.val != b.val){
                return false;
            }
            que.offer(a.left);
            que.offer(b.left);

            que.offer(a.right);
            que.offer(b.right);
        }
        return true;
        
    }
}

// Time = o(n)
// Space = o(n)