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
    public TreeNode recoverFromPreorder(String traversal) {
        return new PreorderTreeParser(traversal).parse();
    }

    private static final class PreorderTreeParser {
        private final String traversal;
        private int position;

        private PreorderTreeParser(String traversal) {
            this.traversal = traversal;
        }

        private TreeNode parse() {
            java.util.Deque<TreeNode> ancestors = new java.util.ArrayDeque<>();
            TreeNode root = null;

            while (position < traversal.length()) {
                int depth = readDepth();
                TreeNode node = new TreeNode(readValue());

                while (ancestors.size() > depth) {
                    ancestors.removeLast();
                }

                if (ancestors.isEmpty()) {
                    root = node;
                } else {
                    TreeNode parent = ancestors.peekLast();
                    if (parent.left == null) {
                        parent.left = node;
                    } else {
                        parent.right = node;
                    }
                }

                ancestors.addLast(node);
            }

            return root;
        }

        private int readDepth() {
            int depth = 0;
            while (position < traversal.length()
                    && traversal.charAt(position) == '-') {
                depth++;
                position++;
            }
            return depth;
        }

        private int readValue() {
            int value = 0;
            while (position < traversal.length()
                    && Character.isDigit(traversal.charAt(position))) {
                value = value * 10 + (traversal.charAt(position) - '0');
                position++;
            }
            return value;
        }
    }
}
