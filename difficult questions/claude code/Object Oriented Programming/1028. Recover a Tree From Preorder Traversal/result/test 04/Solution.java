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

    /**
     * Represents a single node entry from the traversal string:
     * its depth (number of dashes) and its value.
     */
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

    /**
     * Reads the traversal string sequentially, producing one NodeToken at a time.
     */
    private static final class TraversalParser {
        private static final char DASH = '-';

        private final String text;
        private int position;

        TraversalParser(String text) {
            this.text = text;
            this.position = 0;
        }

        boolean hasNext() {
            return position < text.length();
        }

        NodeToken next() {
            int depth = readDepth();
            int value = readValue();
            return new NodeToken(depth, value);
        }

        private int readDepth() {
            int depth = 0;
            while (position < text.length() && text.charAt(position) == DASH) {
                depth++;
                position++;
            }
            return depth;
        }

        private int readValue() {
            int value = 0;
            while (position < text.length() && Character.isDigit(text.charAt(position))) {
                value = value * 10 + (text.charAt(position) - '0');
                position++;
            }
            return value;
        }
    }

    /**
     * Builds the tree incrementally from tokens given in preorder.
     * The stack holds the current path from the root to the last inserted node,
     * so its size always equals the depth of the next expected child.
     */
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

        private void attachToParent(TreeNode parent, TreeNode child) {
            if (parent.left == null) {
                parent.left = child;
            } else {
                parent.right = child;
            }
        }

        TreeNode getRoot() {
            return root;
        }
    }
}
