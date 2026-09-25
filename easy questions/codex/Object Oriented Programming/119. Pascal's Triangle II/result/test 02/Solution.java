import java.util.ArrayList;
import java.util.List;

class Solution {
    private static List<Integer> generatePascalRow(int rowIndex) {
        List<Integer> row = new ArrayList<>(rowIndex + 1);

        for (int position = 0; position <= rowIndex; position++) {
            row.add(1);
        }

        for (int currentRow = 2; currentRow <= rowIndex; currentRow++) {
            for (int position = currentRow - 1; position > 0; position--) {
                row.set(position, row.get(position) + row.get(position - 1));
            }
        }

        return row;
    }

    public List<Integer> getRow(int rowIndex) {
        return generatePascalRow(rowIndex);
    }
}
