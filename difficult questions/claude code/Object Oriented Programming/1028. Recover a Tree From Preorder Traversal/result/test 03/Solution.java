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

/** Represents one token of the traversal: a depth (number of dashes) and a value. */
class Token {
    private final int depth;
    private final int value;

    Token(int depth, int value) {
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

/** Splits the raw traversal string into a sequence of tokens. */
class TraversalTokenizer {
    private final String traversal;
    private int pos;

    TraversalTokenizer(String traversal) {
        this.traversal = traversal;
        this.pos = 0;
    }

    boolean hasNext() {
        return pos < traversal.length();
    }

    Token next() {
        int depth = 0;
        while (pos < traversal.length() && traversal.charAt(pos) == '-') {
            depth++;
            pos++;
        }
        int value = 0;
        while (pos < traversal.length() && Character.isDigit(traversal.charAt(pos))) {
            value = value * 10 + (traversal.charAt(pos) - '0');
            pos++;
        }
        return new Token(depth, value);
    }
}

/** Rebuilds a binary tree from its dash-annotated preorder traversal. */
class TreeRecoverer {
    TreeNode recover(String traversal) {
        TraversalTokenizer tokenizer = new TraversalTokenizer(traversal);
        Deque<TreeNode> path = new ArrayDeque<>(); // ancestors of the next node; size == its depth

        TreeNode root = null;
        while (tokenizer.hasNext()) {
            Token token = tokenizer.next();
            TreeNode node = new TreeNode(token.getValue());

            while (path.size() > token.getDepth()) {
                path.pop();
            }
            if (path.isEmpty()) {
                root = node;
            } else {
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

class Solution {
    public TreeNode recoverFromPreorder(String traversal) {
        return new TreeRecoverer().recover(traversal);
    }

    /** Level-order serialization in LeetCode format (trailing nulls trimmed). */
    static String serialize(TreeNode root) {
        List<String> out = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            if (node == null) {
                out.add("null");
                continue;
            }
            out.add(String.valueOf(node.val));
            queue.add(node.left);
            queue.add(node.right);
        }
        int end = out.size();
        while (end > 0 && out.get(end - 1).equals("null")) {
            end--;
        }
        return out.subList(0, end).toString().replace(" ", "");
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
