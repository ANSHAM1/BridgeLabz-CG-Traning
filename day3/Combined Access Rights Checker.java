//10. Combined Access Rights Checker (View, Edit, Delete)
//Scenario
//        At ArchiveVault, compact numeric permission masks encode three rights inside one single number: 1 = View, 2 = Edit, and 4 = Delete.
//        For example, permission code 5 combines View (1) and Delete (4).
//    Test permission code 5 against each right independently using paired number-flag checks and print Yes/No beside each right.
//        1. Flag Weights: View = 1, Edit = 2, Delete = 4.
//        2. Separate Checks: Report Yes or No for View, Edit, and Delete independently.
//        Problem Requirement
//Decode numeric permission flags (1=View, 2=Edit, 4=Delete) using paired number-flag checks.
//Sample Input
//
//
//Permission Code: 5
//Sample Output
//
//
//Code 5 -> View: Yes | Edit: No | Delete: Yes

class CAR_Checker {

    void checker(int pCode) {

        if (pCode < 0 || pCode > 7) throw new RuntimeException("Invalid Permission Code");

        boolean edit = (pCode & 1) == 1;
        boolean view = ((pCode >> 1) & 1) == 1;
        boolean delete = ((pCode >> 2) & 1) == 1;

        System.out.println("Code " + pCode +
                " -> View: " + (edit? "Yes" : "No") +
                " | Edit: " + (view? "Yes" : "No") +
                " | Delete: " + (delete? "Yes" : "No"));
    }

    public static void main(String[] args) {
        CAR_Checker Checker = new CAR_Checker();

        Checker.checker(6);
    }
}