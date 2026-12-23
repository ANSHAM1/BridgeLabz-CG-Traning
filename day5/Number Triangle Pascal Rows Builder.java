//4. Number Triangle Pascal Rows Builder (5 Rows)
//Scenario
//Math teacher Anita draws 5 symmetrical rows of Pascal's counting triangle on the chalkboard: Row 1 is [1], Row 2 is [1, 1], Row 3 is [1, 2, 1], and every inner entry equals the sum of the two entries directly above it.
//Construct all 5 rows neatly and display each row.
//        1. Outer Edges: Every row starts and ends with 1.
//        2. Inner Rule: Entry (r, c) equals (r-1, c-1) plus (r-1, c).
//Problem Requirement
//Generate and print the first 5 rows of Pascal's number triangle.
//Sample Input
//
//
//Rows: 5
//Sample Output
//
//
//1
//        1 1
//        1 2 1
//        1 3 3 1
//        1 4 6 4 1


import java.awt.*;
import java.util.ArrayList;
import java.util.List;

class NTPR_Builder {

    int factorial(int n) {
        int fac = 1;

        for (int i=1; i<=n; i++) {
            fac *= i;
        }

        return fac;
    }

    int nCr(int n, int r) {
        return factorial(n) / (factorial(r) * factorial(n - r));
    }

    void pascalTriangle(int n) {
        if (n < 1) throw new RuntimeException("Invalid No of Rows");

        for (int i=1; i<=n; i++) {
            for (int j=0; j<=i; j++) {
                System.out.print(nCr(i, j) + " ");
            }
            System.out.println();
        }
    }

    void pascalTriangleOptimal(int n) {
        ArrayList<ArrayList<Integer>> dp = new ArrayList<>();
        dp.add(new ArrayList<>(List.of(1, 1)));

        System.out.println("1 1");

        for (int i=1; i<n; i++) {

            ArrayList<Integer> arr = new ArrayList<>();

            arr.add(1);

            for (int j=1; j<=i; j++) {
                arr.add(dp.get(i-1).get(j-1) + dp.get(i-1).get(j));
            }

            arr.add(1);

            dp.add(arr);

            for (int ele : arr) {
                System.out.print(ele + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        NTPR_Builder Builder = new NTPR_Builder();

        Builder.pascalTriangle(5);

        System.out.println();

        Builder.pascalTriangleOptimal(5);
    }
}