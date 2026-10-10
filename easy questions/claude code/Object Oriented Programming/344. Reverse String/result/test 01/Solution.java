class Solution {
    public void reverseString(char[] s) {
        CharSequenceReverser reverser = new CharSequenceReverser(s);
        reverser.reverse();
    }
}

/**
 * Reverses a character array in-place using two pointers that move
 * towards each other, requiring only O(1) extra memory.
 */
class CharSequenceReverser {
    private final char[] characters;

    CharSequenceReverser(char[] characters) {
        this.characters = characters;
    }

    void reverse() {
        int left = 0;
        int right = characters.length - 1;

        while (left < right) {
            swap(left, right);
            left++;
            right--;
        }
    }

    private void swap(int first, int second) {
        char temporary = characters[first];
        characters[first] = characters[second];
        characters[second] = temporary;
    }
}
