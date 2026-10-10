/**
 * 344. Reverse String
 *
 * Reverses the character array in-place using two pointers.
 * Time: O(n) | Extra space: O(1)
 */
class Solution {

    public void reverseString(char[] s) {
        new CharSequenceReverser(s).reverse();
    }

    /**
     * Encapsulates a character array and the two-pointer state needed to reverse it in-place.
     */
    private static final class CharSequenceReverser {

        private final char[] chars;
        private int left;
        private int right;

        CharSequenceReverser(char[] chars) {
            this.chars = chars;
            this.left = 0;
            this.right = chars.length - 1;
        }

        void reverse() {
            while (hasPairToSwap()) {
                swapCurrentPair();
                moveInward();
            }
        }

        private boolean hasPairToSwap() {
            return left < right;
        }

        private void swapCurrentPair() {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
        }

        private void moveInward() {
            left++;
            right--;
        }
    }
}
