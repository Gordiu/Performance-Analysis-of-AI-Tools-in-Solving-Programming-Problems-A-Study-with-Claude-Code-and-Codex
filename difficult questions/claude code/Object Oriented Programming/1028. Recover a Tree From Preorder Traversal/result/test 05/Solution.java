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

    /** A single entry of the traversal: a node value and its depth. */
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

    /** Reads the traversal string and produces NodeTokens sequentially. */
    private static final class TraversalParser {
        private final String input;
        private int position;

        TraversalParser(String input) {
            this.input = input;
            this.position = 0;
        }

        boolean hasNext() {
            return position < input.length();
        }

        NodeToken next() {
            int depth = readDashes();
            int value = readNumber();
            return new NodeToken(depth, value);
        }

        private int readDashes() {
            int count = 0;
            while (position < input.length() && input.charAt(position) == '-') {
                count++;
                position++;
            }
            return count;
        }

        private int readNumber() {
            int number = 0;
            while (position < input.length() && Character.isDigit(input.charAt(position))) {
                number = number * 10 + (input.charAt(position) - '0');
                position++;
            }
            return number;
        }
    }

    /** Builds the tree incrementally, keeping the current root-to-node path on a stack. */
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
