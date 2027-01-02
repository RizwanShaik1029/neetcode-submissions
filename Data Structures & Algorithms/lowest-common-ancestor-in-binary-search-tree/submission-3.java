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
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null) {
            return null;
        }
        if (root.val == p.val || root.val == q.val) {
            return root;
        }
        TreeNode p1 = lowestCommonAncestor(root.left, p, q);
        TreeNode p2 = lowestCommonAncestor(root.right, p, q);
        if(p1 !=null && p2 !=null)
        {
            return root;
        }
        else if(p1 != null)
        {
            return p1;
        }
        return p2;
    }
}
