class Solution {
    /**
     * Reverses the character array in place using two pointers.
     *
     * @param s the character array to reverse
     */
    public void reverseString(char[] s) {
        int left = 0;
        int right = s.length - 1;

        while (left < right) {
            char temporary = s[left];
            s[left] = s[right];
            s[right] = temporary;

            left++;
            right--;
        }
    }
}
