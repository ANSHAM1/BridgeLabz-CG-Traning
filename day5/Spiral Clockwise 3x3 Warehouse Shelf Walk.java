//1. Spiral Clockwise 3x3 Warehouse Shelf Walk
//Scenario
//Inside a 3-by-3 square shelf grid ([[1,2,3],[4,5,6],[7,8,9]]), inventory drone Zippy inspects every bin strictly along
// a clockwise inward spiral—top row left-to-right, right column top-to-bottom, bottom row right-to-left, left column bottom-to-top,
// then the center cell.
//        Track top, bottom, left, and right boundaries narrowing inward until every cell has been visited once.
//1. Boundary Shrink: Sweep top row (top++), right col (right--), bottom row (bottom--), left col (left++).
//        2. Output: Print all 9 visited bin numbers in spiral order.
//Problem Requirement
//Visit and print every cell of a 3-by-3 grid in clockwise inward spiral order.
//Sample Input
//
//
//3x3 Grid: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
//Sample Output
//
//
//Spiral Order: [1, 2, 3, 6, 9, 8, 7, 4, 5]


import java.util.ArrayList;
import java.util.List;

class ClockwiseInwardSpiral {

    void matrixSpiral(ArrayList<ArrayList<Integer>> matrix) {
        int top = 0;
        int btm = matrix.size() - 1;

        int lft = 0;
        int rht = matrix.getFirst().size() - 1;

        ArrayList<Integer> results = new ArrayList<>();

        while (top <= btm || lft <= rht) {
            for (int i=lft; i<=rht; i++) {
                results.add(matrix.get(top).get(i));
            }
            top++;

            for (int i=top; i<=btm; i++) {
                results.add(matrix.get(i).get(rht));
            }
            rht--;

            for (int i=rht; i>=lft; i--) {
                results.add(matrix.get(btm).get(i));
            }
            btm--;

            for (int i=btm; i>=top; i--) {
                results.add(matrix.get(i).get(lft));
            }
            lft++;
        }

        for (int arr : results) {
            System.out.print(arr + " ");
        }
    }

    public static void main(String[] args) {
        ClockwiseInwardSpiral Spiral = new ClockwiseInwardSpiral();

        ArrayList<ArrayList<Integer>> matrix = new ArrayList<>(List.of(
                new ArrayList<>(List.of(1, 2, 3)),
                new ArrayList<>(List.of(4, 5, 6)),
                new ArrayList<>(List.of(7, 8, 9))
        ));

        Spiral.matrixSpiral(matrix);
    }
}
