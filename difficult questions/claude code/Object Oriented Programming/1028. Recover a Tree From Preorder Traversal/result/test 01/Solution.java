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
}

/**
 * A single entry of the traversal: a node value together with its depth.
 */
class NodeEntry {
    private final int depth;
    private final int value;

    public NodeEntry(int depth, int value) {
        this.depth = depth;
        this.value = value;
    }

    public int getDepth() {
        return depth;
    }

    public int getValue() {
        return value;
    }
}

/**
 * Reads the traversal string and produces one NodeEntry at a time,
 * counting the dashes for the depth and the digits for the value.
 */
class TraversalParser {
    private final String traversal;
    private int position = 0;

    public TraversalParser(String traversal) {
        this.traversal = traversal;
    }

    public boolean hasNext() {
        return position < traversal.length();
    }

    public NodeEntry next() {
        int depth = 0;
        while (position < traversal.length() && traversal.charAt(position) == '-') {
            depth++;
            position++;
        }
        int value = 0;
        while (position < traversal.length() && Character.isDigit(traversal.charAt(position))) {
            value = value * 10 + (traversal.charAt(position) - '0');
            position++;
        }
        return new NodeEntry(depth, value);
    }
}

/**
 * Rebuilds the tree from entries given in preorder. Keeps the current
 * path from the root, so the parent of a new node is the node on the
 * path at depth - 1.
 */
class TreeBuilder {
    private final Deque<TreeNode> path = new ArrayDeque<>();
    private TreeNode root;

    public void add(NodeEntry entry) {
        TreeNode node = new TreeNode(entry.getValue());
        while (path.size() > entry.getDepth()) {
            path.pop();
        }
        if (path.isEmpty()) {
            root = node;
        } else {
            attach(path.peek(), node);
        }
        path.push(node);
    }

    private void attach(TreeNode parent, TreeNode child) {
        if (parent.left == null) {
            parent.left = child;
        } else {
            parent.right = child;
        }
    }

    public TreeNode getRoot() {
        return root;
    }
}
