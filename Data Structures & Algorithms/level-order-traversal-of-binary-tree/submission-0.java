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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> traversal = new ArrayList<>();
        if (root == null) return traversal;
        traversal.add(Arrays.asList(root.val));
        Queue<TreeNode> bfs = new ArrayDeque<>();
        bfs.add(root);
        while (!bfs.isEmpty()) {
            List<Integer> level = new ArrayList<>();
            int currentSize = bfs.size();
            for (int i = 0; i < currentSize; i++) {
                TreeNode nextNode = bfs.poll();
                if (nextNode.left != null) {
                    bfs.add(nextNode.left);
                    level.add(nextNode.left.val);
                }
                if (nextNode.right != null) {
                    bfs.add(nextNode.right);
                    level.add(nextNode.right.val);
                }
            }
            if (!level.isEmpty())
            traversal.add(level);
        }
        return traversal;
    }
}
