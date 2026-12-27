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
        if (root == null) {
            return Collections.emptyList();
        }
        List<Integer> answer = new ArrayList<>();
        Deque<TreeNode> bfs = new ArrayDeque<>();
        bfs.add(root);
        while (!bfs.isEmpty()) {
            int currentSize = bfs.size();
            answer.add(bfs.peekLast().val);
            for (int i = 0; i < currentSize; i++) {
                TreeNode current = bfs.pollFirst();
                if (current.left != null) {
                    bfs.add(current.left);
                }
                if (current.right != null) {
                    bfs.add(current.right);
                }
            }
        }
        return answer;
    }
}
