class Solution {
    public void reverseString(char[] s) {
        int left = 0;
        int right = s.length - 1;

        while (left < right) {
            swap(s, left, right);
            left++;
            right--;
        }
    }

    private void swap(char[] characters, int firstIndex, int secondIndex) {
        char temporary = characters[firstIndex];
        characters[firstIndex] = characters[secondIndex];
        characters[secondIndex] = temporary;
    }
}
