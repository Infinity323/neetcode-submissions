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
    public boolean isValidBST(TreeNode root) {
        return validNode(root, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public boolean validNode(TreeNode node, int leftVal, int rightVal) {
        if (node == null) {
            return true;
        }
        if (node.val >= rightVal || node.val <= leftVal) {
            return false;
        }
        return validNode(node.left, leftVal, node.val) && validNode(node.right, node.val, rightVal);
    }
}
