/*
                 105. Construct Binary Tree from Preorder and Inorder Traversal (Medium lvl)

Given two integer arrays preorder and inorder where preorder is the preorder traversal of a binary tree and inorder is the inorder traversal of the same tree, construct and return the binary tree.

 

Example 1:


Input: preorder = [3,9,20,15,7], inorder = [9,3,15,20,7]
Output: [3,9,20,null,null,15,7]
Example 2:

Input: preorder = [-1], inorder = [-1]
Output: [-1]
 

Constraints:

1 <= preorder.length <= 3000
inorder.length == preorder.length
-3000 <= preorder[i], inorder[i] <= 3000
preorder and inorder consist of unique values.
Each value of inorder also appears in preorder.
preorder is guaranteed to be the preorder traversal of the tree.
inorder is guaranteed to be the inorder traversal of the tree. */

// Approch 1 

class Solution {

    public TreeNode solve(int[] preorder, int[] inorder,
                          int start, int end, int[] idx) {

        if (start > end) {
            return null;
        }

        int rootVal = preorder[idx[0]];

        TreeNode root = new TreeNode(rootVal);

        int i = start;

        for (; i <= end; i++) {
            if (inorder[i] == rootVal) {
                break;
            }
        }

        idx[0]++;

        root.left = solve(preorder, inorder, start, i - 1, idx);

        root.right = solve(preorder, inorder, i + 1, end, idx);

        return root;
    }

    public TreeNode buildTree(int[] preorder, int[] inorder) {

        int[] idx = {0};

        return solve(preorder, inorder, 0, inorder.length - 1, idx);
    }
}
// Time Complexity = o(n2)
// Space Complexity = o(n)




// Approch 2 (Using HashMap)
class Solution {
    int idx = 0;
     HashMap<Integer,Integer> map = new HashMap<>();
public TreeNode solve(int[]preorder,int[] inorder,int start,int end ){

    // Start > end
    if(start > end){
        return null;
    }

    // Find root Val 
    int rootVal = preorder[idx++];
 
 // find root node 
    TreeNode root = new TreeNode(rootVal);

    int i = map.get(rootVal);

    // Find root.left
    root.left = solve(preorder,inorder,start,i-1);
    // find root.right 
    root.right = solve(preorder,inorder,i+1,end);

    return root; 
}

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        int n = inorder.length;
         int idx = 0;
         map.clear();
        for(int i = 0;i<n;i++){
            map.put(inorder[i] , i);
        }
        // Recursive Call 
        return solve(preorder, inorder,0,n-1);
    }
}

// T.C = o(n)
// S.C = o(n)