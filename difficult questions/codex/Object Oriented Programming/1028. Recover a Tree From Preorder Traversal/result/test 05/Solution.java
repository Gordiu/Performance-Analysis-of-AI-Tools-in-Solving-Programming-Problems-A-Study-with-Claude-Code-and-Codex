import java.util.ArrayDeque;
import java.util.Deque;

public class Solution {
    public TreeNode recoverFromPreorder(String traversal) {
        return new TreeRecoverer(new PreorderTokenizer(traversal)).recover();
    }

    private static final class TreeRecoverer {
        private final PreorderTokenizer tokenizer;

        private TreeRecoverer(PreorderTokenizer tokenizer) {
            this.tokenizer = tokenizer;
        }

        private TreeNode recover() {
            Deque<TreeNode> ancestors = new ArrayDeque<>();
            TreeNode root = null;

            while (tokenizer.hasNext()) {
                NodeToken token = tokenizer.next();
                TreeNode node = new TreeNode(token.value);

                while (ancestors.size() > token.depth) {
                    ancestors.pop();
                }

                if (ancestors.isEmpty()) {
                    root = node;
                } else {
                    attachChild(ancestors.peek(), node);
                }

                ancestors.push(node);
            }

            return root;
        }

        private void attachChild(TreeNode parent, TreeNode child) {
            if (parent.left == null) {
                parent.left = child;
            } else {
                parent.right = child;
            }
        }
    }

    private static final class PreorderTokenizer {
        private final String traversal;
        private int position;

        private PreorderTokenizer(String traversal) {
            this.traversal = traversal;
        }

        private boolean hasNext() {
            return position < traversal.length();
        }

        private NodeToken next() {
            int depth = 0;
            while (traversal.charAt(position) == '-') {
                depth++;
                position++;
            }

            int value = 0;
            while (position < traversal.length()
                    && Character.isDigit(traversal.charAt(position))) {
                value = value * 10 + traversal.charAt(position) - '0';
                position++;
            }

            return new NodeToken(depth, value);
        }
    }

    private static final class NodeToken {
        private final int depth;
        private final int value;

        private NodeToken(int depth, int value) {
            this.depth = depth;
            this.value = value;
        }
    }
}
