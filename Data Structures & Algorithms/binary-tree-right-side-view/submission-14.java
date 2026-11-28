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
    public List<Integer> rightSideView(TreeNode root) {


        List<Integer> res = new ArrayList<>();
        if (root == null) {
            return res;
        }
        Deque<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        while (!q.isEmpty()){
            int level_size = q.size();
            for (int i = 0; i < level_size; i++){
                TreeNode node = q.poll();
                if (i == level_size - 1) {
                    res.add(node.val);
                }
                if (node.left!=null){
                    q.offer(node.left);
                }
                if (node.right!=null) {
                    q.offer(node.right);
                }
            }
        }
        return res;

    }
}
