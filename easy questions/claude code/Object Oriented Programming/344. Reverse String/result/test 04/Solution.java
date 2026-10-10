/**
 * 344. Reverse String
 *
 * Reverses an array of characters in-place using O(1) extra memory.
 */
class Solution {

    public void reverseString(char[] s) {
        Reverser reverser = new TwoPointerReverser();
        reverser.reverse(new CharSequenceBuffer(s));
    }
}

/**
 * Abstraction of a strategy able to reverse a buffer of characters.
 */
interface Reverser {

    void reverse(CharSequenceBuffer buffer);
}

/**
 * Reverses the buffer by walking two pointers from the ends towards the middle,
 * swapping the characters they point to. Time O(n), extra space O(1).
 */
class TwoPointerReverser implements Reverser {

    @Override
    public void reverse(CharSequenceBuffer buffer) {
        int left = 0;
        int right = buffer.length() - 1;

        while (left < right) {
            buffer.swap(left, right);
            left++;
            right--;
        }
    }
}

/**
 * Encapsulates the underlying character array, exposing only the operations
 * needed to manipulate it in-place. No copy of the array is made.
 */
class CharSequenceBuffer {

    private final char[] chars;

    CharSequenceBuffer(char[] chars) {
        if (chars == null) {
            throw new IllegalArgumentException("The character array must not be null.");
        }
        this.chars = chars;
    }

    int length() {
        return chars.length;
    }

    void swap(int i, int j) {
        char temp = chars[i];
        chars[i] = chars[j];
        chars[j] = temp;
    }
}
