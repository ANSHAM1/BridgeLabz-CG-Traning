//3. Terrain Map Saddle-Point Lookout Spotter
//        Scenario
//Hiker Arjun searches a 3-by-3 elevation grid ([[3,7,8],[9,11,13],[15,16,17]]) for a special saddle lookout—a point that is strictly
// the lowest elevation in its own row AND simultaneously the highest elevation in its own column.
//Check each row's minimum value and verify whether that exact cell is also the maximum in its column.
//        1. Dual Condition: Cell must be minimum in its row and maximum in its column.
//        2. Output: Print the value and 1-based row/column position.
//Problem Requirement
//Find the saddle point (row minimum and column maximum) inside a 3-by-3 elevation grid.
//Sample Input
//
//
//Grid: [[3, 7, 8], [9, 11, 13], [15, 16, 17]]
//Sample Output
//
//
//
//Saddle Point: 15 at (Row 3, Col 1)


import java.util.HashMap;
import java.util.Map;

class TMSPL_Spotter {

    int column_max_idx(int[][] matrix, int col) {
        int max = Integer.MIN_VALUE;

        int x = 0;

        for (int row = 0; row < matrix.length; row++) {
            if (col < matrix[0].length) {
                int val = matrix[row][col];

                if (val > max) {
                    max = val;

                    x = row;
                }
            }
        }

        return x;
    }

    int row_min_idx(int[][] matrix, int row) {
        int min = Integer.MAX_VALUE;

        int x = 0;

        for (int col = 0; col < matrix.length; col++) {
            if (row < matrix[0].length) {
                int val = matrix[row][col];

                if (val < min) {
                    min = val;

                    x = col;
                }
            }
        }

        return x;
    }

    void lookoutSpotter(int[][] matrix) {

        Map<Integer, Integer> min_loc = new HashMap<>();
        Map<Integer, Integer> max_loc = new HashMap<>();

        int h = matrix.length;
        int w = matrix[0].length;

        for (int i=0; i<h; i++) {
            min_loc.put(i, row_min_idx(matrix, i));
            max_loc.put(i, column_max_idx(matrix, i));
        }

        for (Map.Entry<Integer, Integer> entry : min_loc.entrySet()) {
            int key = entry.getKey();
            int value = entry.getValue();

            if (max_loc.containsKey(value) && max_loc.get(value) == key) {
                System.out.println("Saddle Point: " + matrix[key][value] +
                        " at (Row " + (key + 1) + ", Col " + (value + 1) + ")");
                return;
            }
        }
    }

    public static void main(String[] args) {
        TMSPL_Spotter Spotter = new TMSPL_Spotter();

        int[][] matrix = {{3, 7, 8}, {9, 11, 13}, {15, 16, 17}};

        Spotter.lookoutSpotter(matrix);
    }
}