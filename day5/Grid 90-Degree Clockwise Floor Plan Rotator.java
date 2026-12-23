//2. Grid 90-Degree Clockwise Floor Plan Rotator
//        Scenario
//        Architect Diya rotates a 3-by-3 floor-plan grid ([[1,2,3],[4,5,6],[7,8,9]]) exactly 90 degrees clockwise so the top entrance faces right instead.
//        Swap row and column positions, then reverse every row left-to-right to achieve the crisp 90-degree clockwise rotation in place.
//        1. Two-Step Rotation: First flip across main diagonal, then reverse each row left to right.
//        2. Print: Display all 3 rotated rows.
//        Problem Requirement
//        Rotate a 3-by-3 square grid 90 degrees clockwise in place and print the rotated rows.
//        Sample Input
//
//
//        Original: [[1, 2, 3],
//                   [4, 5, 6],
//                   [7, 8, 9]]
//
//        Sample Output
//        Rotated 90 Clockwise:
//        [7, 4, 1]
//        [8, 5, 2]
//        [9, 6, 3]


class CFP_Rotator {

    void matrixRotator(int[][] matrix) {

        for (int i=0; i<matrix.length; i++) {
            for (int j=i+1; j<matrix[i].length; j++) {
                matrix[i][j] = matrix[i][j] ^ matrix[j][i];
                matrix[j][i] = matrix[i][j] ^ matrix[j][i];
                matrix[i][j] = matrix[i][j] ^ matrix[j][i];
            }
        }

        for (int i=0; i<matrix.length; i++) {
            int j = 0, k = matrix[0].length - 1;

            while (j < k) {
                matrix[i][j] = matrix[i][j] ^ matrix[i][k];
                matrix[i][k] = matrix[i][j] ^ matrix[i][k];
                matrix[i][j] = matrix[i][j] ^ matrix[i][k];

                j++;
                k--;
            }
        }

        for (int[] arr : matrix) {
            for (int ele : arr) {
                System.out.print(ele + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        CFP_Rotator Rotator = new CFP_Rotator();

        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};

        Rotator.matrixRotator(matrix);
    }
}
