import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> getRow(int rowIndex) {
        return buildRow(rowIndex);
    }

    static List<Integer> buildRow(int rowIndex) {
        List<Integer> row = new ArrayList<>();
        row.add(1);
        for (int i = 0; i < rowIndex; i++) {
            row = nextRow(row);
        }
        return row;
    }

    static List<Integer> nextRow(List<Integer> previous) {
        List<Integer> row = new ArrayList<>();
        row.add(1);
        for (int i = 1; i < previous.size(); i++) {
            row.add(previous.get(i - 1) + previous.get(i));
        }
        row.add(1);
        return row;
    }
}
