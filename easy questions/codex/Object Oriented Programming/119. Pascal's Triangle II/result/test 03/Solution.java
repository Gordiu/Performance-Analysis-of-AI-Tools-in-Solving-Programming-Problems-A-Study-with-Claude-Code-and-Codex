import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> row = new ArrayList<>();
        row.add(1);

        for (int currentRow = 1; currentRow <= rowIndex; currentRow++) {
            row.add(1);

            for (int column = currentRow - 1; column > 0; column--) {
                row.set(column, row.get(column) + row.get(column - 1));
            }
        }

        return row;
    }
}
