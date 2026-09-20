import java.util.ArrayDeque;
import java.util.Deque;

public class Solution {
    public TreeNode recoverFromPreorder(String traversal) {
        return new PreorderTreeBuilder(traversal).build();
    }

    private static final class PreorderTreeBuilder {
        private final String traversal;
        private int index;

        private PreorderTreeBuilder(String traversal) {
            this.traversal = traversal;
        }

        private TreeNode build() {
            Deque<TreeNode> ancestors = new ArrayDeque<>();
            TreeNode root = null;

            while (index < traversal.length()) {
                NodeData nodeData = readNextNode();
                TreeNode current = new TreeNode(nodeData.value);

                while (ancestors.size() > nodeData.depth) {
                    ancestors.pop();
                }

                if (ancestors.isEmpty()) {
                    root = current;
                } else {
                    TreeNode parent = ancestors.peek();
                    if (parent.left == null) {
                        parent.left = current;
                    } else {
                        parent.right = current;
                    }
                }

                ancestors.push(current);
            }

            return root;
        }

        private NodeData readNextNode() {
            int depth = 0;
            while (index < traversal.length() && traversal.charAt(index) == '-') {
                depth++;
                index++;
            }

            int value = 0;
            while (index < traversal.length() && Character.isDigit(traversal.charAt(index))) {
                value = value * 10 + traversal.charAt(index) - '0';
                index++;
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
