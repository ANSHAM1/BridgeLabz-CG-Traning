//6. Grid Row-Zero Cleaner (Without Chain Reaction)
//Scenario
//        At GridLogic, a 3-by-3 status sheet ([[1,1,1],[1,0,1],[1,1,1]]) flags failed sectors using 0. Whenever a 0 appears,
//        its entire row and entire column must turn to 0—careful not to turn the whole sheet into zeros accidentally while sweeping!
//First record which rows and columns hold an original 0, then apply the zeroing cleanly in a second pass.
//1. Two-Pass Rule: Record zero rows and zero columns separately before overwriting.
//2. Print: Display all 3 updated rows.
//Problem Requirement
//Zero out every row and column containing an original 0 inside a 3-by-3 grid without cascading.
//        Sample Input
//
//
//Grid: [[1, 1, 1], [1, 0, 1], [1, 1, 1]]
//Sample Output
//
//
//        [1, 0, 1]
//        [0, 0, 0]
//        [1, 0, 1]


import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class GR_ZeroCleaner {

    void zeroCleaner(int[][] arr) {

        int cl = arr.length;
        int rl = arr[0].length;

        Set<Integer> row_set = new HashSet<>();
        Set<Integer> col_set = new HashSet<>();

        for (int i=0; i<cl; i++) {
            for (int j=0; j<rl; j++) {
                if (arr[i][j] == 0) {
                    col_set.add(i);
                    row_set.add(j);
                }
            }
        }

        for (int row : row_set) {
            for (int i=0; i<rl; i++) {
                arr[i][row] = 0;
            }
        }

        for (int col : col_set) {
            for (int i=0; i<cl; i++) {
                arr[col][i] = 0;
            }
        }

        for (int[] ints : arr) {
            for (int j = 0; j < rl; j++) {
                System.out.print(ints[j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        GR_ZeroCleaner Cleaner = new GR_ZeroCleaner();

        int[][] arr = {{1, 1, 1}, {1, 0, 1}, {1, 1, 1}};

        Cleaner.zeroCleaner(arr);
    }
}