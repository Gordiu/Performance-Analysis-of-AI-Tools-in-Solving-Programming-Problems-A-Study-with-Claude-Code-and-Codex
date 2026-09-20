import java.util.ArrayDeque;
import java.util.Deque;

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
public class Solution {
    public TreeNode recoverFromPreorder(String traversal) {
        return new PreorderTreeBuilder(traversal).build();
    }

    private static final class PreorderTreeBuilder {
        private final String traversal;
        private int position;

        private PreorderTreeBuilder(String traversal) {
            this.traversal = traversal;
        }

        private TreeNode build() {
            Deque<TreeNode> ancestors = new ArrayDeque<>();
            TreeNode root = null;

            while (position < traversal.length()) {
                NodeData data = readNode();
                TreeNode node = new TreeNode(data.value);

                while (ancestors.size() > data.depth) {
                    ancestors.pop();
                }

                if (ancestors.isEmpty()) {
                    root = node;
                } else {
                    TreeNode parent = ancestors.peek();
                    if (parent.left == null) {
                        parent.left = node;
                    } else {
                        parent.right = node;
                    }
                }

                ancestors.push(node);
            }

            return root;
        }

        private NodeData readNode() {
            int depth = 0;
            while (position < traversal.length()
                    && traversal.charAt(position) == '-') {
                depth++;
                position++;
            }

            int value = 0;
            while (position < traversal.length()
                    && Character.isDigit(traversal.charAt(position))) {
                value = value * 10 + (traversal.charAt(position) - '0');
                position++;
            }

            return new NodeData(depth, value);
        }
    }

    private static final class NodeData {
        private final int depth;
        private final int value;

        private NodeData(int depth, int value) {
            this.depth = depth;
            this.value = value;
        }
    }
}
