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
class Solution {
    public TreeNode recoverFromPreorder(String traversal) {
        TraversalParser parser = new TraversalParser(traversal);
        TreeBuilder builder = new TreeBuilder();

        while (parser.hasNext()) {
            builder.add(parser.next());
        }

        return builder.getRoot();
    }

    /** A node value paired with its depth in the tree. */
    private static final class NodeToken {
        private final int depth;
        private final int value;

        NodeToken(int depth, int value) {
            this.depth = depth;
            this.value = value;
        }

        int getDepth() {
            return depth;
        }

        int getValue() {
            return value;
        }
    }

    /** Reads the traversal string and produces one token per node. */
    private static final class TraversalParser {
        private static final char DASH = '-';

        private final String traversal;
        private int position;

        TraversalParser(String traversal) {
            this.traversal = traversal;
            this.position = 0;
        }

        boolean hasNext() {
            return position < traversal.length();
        }

        NodeToken next() {
            int depth = readDepth();
            int value = readValue();
            return new NodeToken(depth, value);
        }

        private int readDepth() {
            int depth = 0;
            while (hasNext() && traversal.charAt(position) == DASH) {
                depth++;
                position++;
            }
            return depth;
        }

        private int readValue() {
            int value = 0;
            while (hasNext() && Character.isDigit(traversal.charAt(position))) {
                value = value * 10 + (traversal.charAt(position) - '0');
                position++;
            }
            return value;
        }
    }

    /** Builds the tree from tokens arriving in preorder. */
    private static final class TreeBuilder {
        private final Deque<TreeNode> path = new ArrayDeque<>();
        private TreeNode root;

        void add(NodeToken token) {
            TreeNode node = new TreeNode(token.getValue());

            while (path.size() > token.getDepth()) {
                path.pop();
            }

            if (path.isEmpty()) {
                root = node;
            } else {
                attachToParent(path.peek(), node);
            }

            path.push(node);
        }

        TreeNode getRoot() {
            return root;
        }

        private void attachToParent(TreeNode parent, TreeNode child) {
            if (parent.left == null) {
                parent.left = child;
            } else {
                parent.right = child;
            }
        }
    }
}
