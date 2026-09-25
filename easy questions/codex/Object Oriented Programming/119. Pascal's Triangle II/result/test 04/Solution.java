import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> row = new ArrayList<>();
        row.add(1);

        for (int position = 1; position <= rowIndex; position++) {
            long nextValue = (long) row.get(position - 1)
                    * (rowIndex - position + 1) / position;
            row.add((int) nextValue);
        }

        return row;
    }
}
