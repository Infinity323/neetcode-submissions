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
        return helper(root, Integer.MIN_VALUE);
    }

        private int helper(TreeNode node, int minValue) {
        if (node != null) {
            return (node.val >= minValue ? 1 : 0)
                    + helper(node.left, Math.max(node.val, minValue))
                    + helper(node.right, Math.max(node.val, minValue));
        }
        return 0;
    }
}
