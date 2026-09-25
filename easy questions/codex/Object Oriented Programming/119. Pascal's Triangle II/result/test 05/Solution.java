import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> row = new ArrayList<>();
        row.add(1);

        for (int currentRow = 1; currentRow <= rowIndex; currentRow++) {
            row.add(1);

            for (int position = currentRow - 1; position > 0; position--) {
                row.set(position, row.get(position) + row.get(position - 1));
            }
        }

        return row;
    }
}
