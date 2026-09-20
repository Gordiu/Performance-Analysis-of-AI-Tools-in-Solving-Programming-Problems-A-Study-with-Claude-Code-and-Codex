import java.util.ArrayList;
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

/** Reads a dash-annotated preorder traversal with one-token lookahead. */
class TraversalReader {
    private final String text;
    private int pos = 0;

    TraversalReader(String text) {
        this.text = text;
    }

    boolean hasMore() {
        return pos < text.length();
    }

    /** Depth of the upcoming node (count of dashes), without consuming anything. */
    int peekDepth() {
        int p = pos;
        while (p < text.length() && text.charAt(p) == '-') {
            p++;
        }
        return p - pos;
    }

    /** Consumes the dashes and digits of the next node and returns its value. */
    int readValue() {
        while (pos < text.length() && text.charAt(pos) == '-') {
            pos++;
        }
        int value = 0;
        while (pos < text.length() && Character.isDigit(text.charAt(pos))) {
            value = value * 10 + (text.charAt(pos) - '0');
            pos++;
        }
        return value;
    }
}

/** Rebuilds a binary tree recursively: each node claims the following deeper nodes as children. */
class PreorderTreeBuilder {
    private final TraversalReader reader;

    PreorderTreeBuilder(String traversal) {
        this.reader = new TraversalReader(traversal);
    }

    TreeNode build() {
        return buildNode(0);
    }

    private TreeNode buildNode(int depth) {
        TreeNode node = new TreeNode(reader.readValue());
        if (reader.hasMore() && reader.peekDepth() == depth + 1) {
            node.left = buildNode(depth + 1);
        }
        if (reader.hasMore() && reader.peekDepth() == depth + 1) {
            node.right = buildNode(depth + 1);
        }
        return node;
    }
}

class Solution {
    public TreeNode recoverFromPreorder(String traversal) {
        return new PreorderTreeBuilder(traversal).build();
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
