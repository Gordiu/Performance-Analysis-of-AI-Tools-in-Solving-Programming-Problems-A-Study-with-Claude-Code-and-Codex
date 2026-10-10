import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> getRow(int rowIndex) {
        return getRowValues(rowIndex);
    }

    static List<Integer> getRowValues(int rowIndex) {
        int[] row = new int[rowIndex + 1];
        row[0] = 1;
        for (int i = 1; i <= rowIndex; i++) {
            for (int j = i; j > 0; j--) {
                row[j] += row[j - 1];
            }
        }

        List<Integer> result = new ArrayList<>(rowIndex + 1);
        for (int value : row) {
            result.add(value);
        }
        return result;
    }
}
