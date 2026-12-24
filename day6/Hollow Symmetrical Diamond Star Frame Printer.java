//9. Hollow Symmetrical Diamond Star Frame Printer
//Scenario
//Craft fair designer Maya stencils a neat 7-row symmetrical hollow diamond using '*'
// edges and blank inner spaces—widening from Row 1 to Row 4, then mirroring cleanly back down to Row 7.
//Print the full upper and lower halves using nested spacing and border rules.
//        Symmetry: Half-height 4 builds 7 rows total (rows 1..4 up, 3..1 down).
//Hollow Edges: Only outer star borders print '*' while inner cells stay spaces.
//Problem Requirement
//Print a 7-row hollow symmetrical star diamond using nested repetitions.
//Sample Input
//Half Height: 4 (Total 7 rows)


class HSDSF_Printer {

    void printer(int n) {

        System.out.println(" ".repeat(n - 1) + "*");

        for (int i=n-1; i>0; i--) {
            System.out.println(" ".repeat(i-1) + "*" + " ".repeat(2 *(n - i) - 1) + "*");
        }

        for (int i=1; i<n-1; i++) {
            System.out.println(" ".repeat(i) + "*" + " ".repeat(2 *(n - i) - 3) + "*");
        }

        System.out.println(" ".repeat(n - 1) + "*");
    }

    public static void main(String[] args) {
        HSDSF_Printer DiamondPrinter = new HSDSF_Printer();

        DiamondPrinter.printer(5);
    }
}