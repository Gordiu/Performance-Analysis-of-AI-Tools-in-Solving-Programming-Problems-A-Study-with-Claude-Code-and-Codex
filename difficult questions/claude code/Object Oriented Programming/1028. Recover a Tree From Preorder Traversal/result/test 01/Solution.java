import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.LinkedList;

/**
 * Definition for a binary tree node.
 */
class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {
    }

    TreeNode(int val) {
        this.val = val;
    }

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

/**
 * A single token of the traversal string: a depth (number of dashes)
 * paired with a node value.
 */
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

/**
 * Converts the raw traversal string into a sequence of tokens.
 */
class TraversalTokenizer {
    private final String input;
    private int position;

    TraversalTokenizer(String input) {
        this.input = input;
        this.position = 0;
    }

    List<Token> tokenize() {
        List<Token> tokens = new ArrayList<>();
        while (position < input.length()) {
            int depth = readDashes();
            int value = readNumber();
            tokens.add(new Token(depth, value));
        }
        return tokens;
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
        int value = 0;
        while (position < input.length() && Character.isDigit(input.charAt(position))) {
            value = value * 10 + (input.charAt(position) - '0');
            position++;
        }
        return value;
    }
}

/**
 * Rebuilds a binary tree from a list of (depth, value) tokens given in
 * preorder. Uses a recursive descent: a node at depth D owns the following
 * tokens with depth D + 1 as its children (left first, then right).
 */
class TreeBuilder {
    private final List<Token> tokens;
    private int index;

    TreeBuilder(List<Token> tokens) {
        this.tokens = tokens;
        this.index = 0;
    }

    TreeNode build() {
        if (tokens.isEmpty()) {
            return null;
        }
        return buildNode(0);
    }

    private TreeNode buildNode(int depth) {
        TreeNode node = new TreeNode(tokens.get(index).getValue());
        index++;

        if (hasChildAt(depth + 1)) {
            node.left = buildNode(depth + 1);
        }
        if (hasChildAt(depth + 1)) {
            node.right = buildNode(depth + 1);
        }
        return node;
    }

    private boolean hasChildAt(int depth) {
        return index < tokens.size() && tokens.get(index).getDepth() == depth;
    }
}

public class Solution {
    public TreeNode recoverFromPreorder(String traversal) {
        List<Token> tokens = new TraversalTokenizer(traversal).tokenize();
        return new TreeBuilder(tokens).build();
    }

    // ---- Local test helpers (not part of the LeetCode submission) ----

    private static String levelOrder(TreeNode root) {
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
        return out.subList(0, end).toString();
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        String[] inputs = {
            "1-2--3--4-5--6--7",
            "1-2--3---4-5--6---7",
            "1-401--349---90--88"
        };
        for (String input : inputs) {
            System.out.println(input + " -> " + levelOrder(solution.recoverFromPreorder(input)));
        }
    }
}
