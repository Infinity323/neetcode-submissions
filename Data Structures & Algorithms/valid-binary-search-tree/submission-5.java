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
        return validate(root, -1001, 1001);
    }

    boolean validate(TreeNode node, int min, int max) {
        if (node == null) {
            return true;
        }
        if (node.left != null && (node.left.val >= node.val || node.left.val <= min)) {
            return false;
        }
        if (node.right != null && (node.right.val <= node.val || node.right.val >= max)) {
            return false;
        }
        return validate(node.left, min, node.val) && validate(node.right, node.val, max);
    }
}
