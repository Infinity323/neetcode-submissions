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

    private int kthSmallest = Integer.MIN_VALUE;
    private int count = 0;

    public int kthSmallest(TreeNode root, int k) {
        helper(root, k);
        return kthSmallest;
    }

    public void helper(TreeNode node, int k) {
        if (node == null) {
            return;
        }
        helper(node.left, k);
        if (node.val > kthSmallest && count != k) {
            kthSmallest = node.val;
            count++;
        }
        helper(node.right, k);
    }
}
