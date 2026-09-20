import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}

/** Reads (depth, value) tokens sequentially from a traversal string. */
class TraversalReader {
    private final String text;
    private int pos = 0;
    private int depth;
    private int value;

    TraversalReader(String text) {
        this.text = text;
    }

    /** Advances to the next token; returns false when the input is exhausted. */
    boolean next() {
        if (pos >= text.length()) {
            return false;
        }
        depth = 0;
        while (text.charAt(pos) == '-') {
            depth++;
            pos++;
        }
        value = 0;
        while (pos < text.length() && Character.isDigit(text.charAt(pos))) {
            value = value * 10 + (text.charAt(pos) - '0');
            pos++;
        }
        return true;
    }

    int depth() {
        return depth;
    }

    int value() {
        return value;
    }
}

/** Rebuilds a binary tree from its dash-annotated preorder traversal. */
class TreeRecoverer {
    TreeNode recover(String traversal) {
        TraversalReader reader = new TraversalReader(traversal);
        Deque<TreeNode> path = new ArrayDeque<>();
        TreeNode root = null;

        while (reader.next()) {
            TreeNode node = new TreeNode(reader.value());
            if (root == null) {
                root = node;
            } else {
                // Unwind until the top of the stack is the parent (depth - 1).
                while (path.size() > reader.depth()) {
                    path.pop();
                }
                TreeNode parent = path.peek();
                if (parent.left == null) {
                    parent.left = node;
                } else {
                    parent.right = node;
                }
            }
            path.push(node);
        }
        return root;
    }
}

public class Solution {
    public TreeNode recoverFromPreorder(String traversal) {
        return new TreeRecoverer().recover(traversal);
    }

    /** Level-order serialization in LeetCode format (trailing nulls trimmed). */
    private static String serialize(TreeNode root) {
        List<String> out = new ArrayList<>();
        Deque<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            TreeNode n = queue.poll();
            if (n == null) {
                out.add("null");
            } else {
                out.add(String.valueOf(n.val));
                queue.add(n.left);
                queue.add(n.right);
            }
        }
        int end = out.size();
        while (end > 0 && out.get(end - 1).equals("null")) {
            end--;
        }
        return out.subList(0, end).toString().replace(" ", "");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        String[] inputs = {
            "1-2--3--4-5--6--7",
            "1-2--3---4-5--6---7",
            "1-401--349---90--88"
        };
        for (String in : inputs) {
            System.out.println(in + " -> " + serialize(s.recoverFromPreorder(in)));
        }
    }
}
