import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {}

    TreeNode(int val) {
        this.val = val;
    }

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

/** A single parsed entry of the traversal: a node value and its depth. */
class TraversalToken {
    private final int depth;
    private final int value;

    TraversalToken(int depth, int value) {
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

/** Splits the raw traversal string into (depth, value) tokens. */
class TraversalTokenizer {
    private final String input;
    private int pos = 0;

    TraversalTokenizer(String input) {
        this.input = input;
    }

    boolean hasNext() {
        return pos < input.length();
    }

    TraversalToken next() {
        int depth = 0;
        while (pos < input.length() && input.charAt(pos) == '-') {
            depth++;
            pos++;
        }
        int value = 0;
        while (pos < input.length() && Character.isDigit(input.charAt(pos))) {
            value = value * 10 + (input.charAt(pos) - '0');
            pos++;
        }
        return new TraversalToken(depth, value);
    }
}

/** Rebuilds the tree using a stack that holds the current root-to-node path. */
class TreeRecoverer {
    private final Deque<TreeNode> path = new ArrayDeque<>();

    TreeNode recover(String traversal) {
        TraversalTokenizer tokenizer = new TraversalTokenizer(traversal);
        while (tokenizer.hasNext()) {
            TraversalToken token = tokenizer.next();
            attach(token);
        }
        return path.isEmpty() ? null : path.peekLast();
    }

    private void attach(TraversalToken token) {
        TreeNode node = new TreeNode(token.getValue());

        // Pop until the top of the stack is the parent (depth - 1).
        while (path.size() > token.getDepth()) {
            path.pop();
        }

        if (!path.isEmpty()) {
            TreeNode parent = path.peek();
            if (parent.left == null) {
                parent.left = node; // a lone child is always the left one
            } else {
                parent.right = node;
            }
        }
        path.push(node);
    }
}

public class Solution {
    public TreeNode recoverFromPreorder(String traversal) {
        return new TreeRecoverer().recover(traversal);
    }

    // ---------- simple demo / self-check ----------

    /** Level-order serialization in LeetCode format (trailing nulls removed). */
    private static String serialize(TreeNode root) {
        List<String> out = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            TreeNode n = queue.poll();
            if (n == null) {
                out.add("null");
                continue;
            }
            out.add(String.valueOf(n.val));
            queue.add(n.left);
            queue.add(n.right);
        }
        int end = out.size();
        while (end > 0 && out.get(end - 1).equals("null")) {
            end--;
        }
        return "[" + String.join(",", out.subList(0, end)) + "]";
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        String[] inputs = {
            "1-2--3--4-5--6--7",
            "1-2--3---4-5--6---7",
            "1-401--349---90--88"
        };
        for (String input : inputs) {
            System.out.println(input + " -> " + serialize(solution.recoverFromPreorder(input)));
        }
    }
}
