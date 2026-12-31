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
    boolean flag=true;
    public boolean isBalanced(TreeNode root) {
        if(root == null)
        {
            return true;
        }
        int left = checkHeight(root);
        // int right = checkHeight(root.right);
        // if(Math.abs(left-right) > 1)
        // {
        //     return false;
        // }
        // return (isBalanced(root.left) && isBalanced(root.right));
        return flag;
    }
    public int checkHeight(TreeNode root)
    {
        if(root == null)
        {
            return 0;
        }
        int l = checkHeight(root.left);
        int r = checkHeight(root.right);
        if(Math.abs(l-r) > 1)
        {
            flag = false;
            return 0;
        }
        return 1+Math.max(l,r);
    }
}
