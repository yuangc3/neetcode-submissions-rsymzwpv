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
    public int goodNodes(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return dfs(root, root.val);
    }
    private int dfs(TreeNode node, int total) {
        if (node == null) {
            return 0;
        }
        int res = 0;
        if (node.val >= total) {
            res = 1;
        } else {
            res = 0;
        }
        total = Math.max(node.val, total); 
        res += dfs(node.left, total);
        res += dfs(node.right, total);
        return res; 
    }
}
