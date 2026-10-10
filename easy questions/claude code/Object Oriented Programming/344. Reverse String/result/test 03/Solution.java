class Solution {
    public void reverseString(char[] s) {
        ReversibleCharArray reversible = new ReversibleCharArray(s);
        reversible.reverse();
    }
}

/**
 * Wraps a character array and reverses it in-place.
 * Uses two indices that move towards the middle, so only O(1) extra memory is needed.
 */
class ReversibleCharArray {
    private final char[] chars;

    ReversibleCharArray(char[] chars) {
        if (chars == null) {
            throw new IllegalArgumentException("chars must not be null");
        }
        this.chars = chars;
    }

    void reverse() {
        for (int left = 0, right = chars.length - 1; left < right; left++, right--) {
            swap(left, right);
        }
    }

    private void swap(int i, int j) {
        char temp = chars[i];
        chars[i] = chars[j];
        chars[j] = temp;
    }
}
