public class Solution {
    public TreeNode recoverFromPreorder(String traversal) {
        return new PreorderTreeParser(traversal).parse();
    }

    private static final class PreorderTreeParser {
        private final String traversal;
        private int position;

        private PreorderTreeParser(String traversal) {
            this.traversal = traversal;
        }

        private TreeNode parse() {
            return parseNodeAtDepth(0);
        }

        private TreeNode parseNodeAtDepth(int expectedDepth) {
            int nodeStart = position;
            int actualDepth = countDashes();

            if (actualDepth != expectedDepth) {
                position = nodeStart;
                return null;
            }

            int value = readValue();
            TreeNode node = new TreeNode(value);
            node.left = parseNodeAtDepth(expectedDepth + 1);
            node.right = parseNodeAtDepth(expectedDepth + 1);
            return node;
        }

        private int countDashes() {
            int depth = 0;
            while (position < traversal.length()
                    && traversal.charAt(position) == '-') {
                position++;
                depth++;
            }
            return depth;
        }

        private int readValue() {
            int value = 0;
            while (position < traversal.length()
                    && Character.isDigit(traversal.charAt(position))) {
                value = value * 10 + (traversal.charAt(position) - '0');
                position++;
            }
            return value;
        }
    }
}
