/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public int findSecondMinimumValue(TreeNode root) {

        return dfs(root, root.val);
        
    }

    public int dfs(TreeNode root , int min) 
    {
       if(root ==null)  
       {
        return -1;
       }
       if(root.val>min) 
       {
        return root.val;
       }

       int lft =  dfs(root.left , root.val);
       int rgt =  dfs(root.right , root.val);
       if(lft == -1) 
       {
        return rgt;
       }
       if(rgt==-1) 
       {
        return lft;
       }
         return Math.min(lft, rgt);
    }
}