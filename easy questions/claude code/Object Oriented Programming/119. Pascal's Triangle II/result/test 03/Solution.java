import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> getRow(int rowIndex) {
        return buildRow(rowIndex);
    }

    private static List<Integer> buildRow(int rowIndex) {
        List<Integer> row = new ArrayList<>(rowIndex + 1);
        row.add(1);
        for (int k = 1; k <= rowIndex; k++) {
            long value = (long) row.get(k - 1) * (rowIndex - k + 1) / k;
            row.add((int) value);
        }
        return row;
    }
}
