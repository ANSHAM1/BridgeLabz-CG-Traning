//11. Bank Deposit Batch Multi-Rule Filter With Early Abort
//        Scenario
//Auditor Rekha checks a deposit log ([500, 0, 1200, 99999, 300], where 0 = canceled slip to skip and 99999 = emergency freeze code).
// Skip canceled 0 slips cleanly, and halt the entire audit immediately if emergency code 99999 shows up.
//Print every counted slip, skipped canceled slips, freeze warning, and total valid cash audited before the freeze.
//        1. Canceled Skip: Skip 0 entries cleanly.
//        2. Emergency Halt: Stop processing completely upon seeing 99999.
//Problem Requirement
//Process deposit amounts while skipping 0 entries and aborting completely on sentinel 99999.
//Sample Input
//
//
//Deposits (Rs): [500, 0, 1200, 99999, 300]
//Sample Output
//
//
//
//Skipped canceled slip
//Emergency freeze triggered!
//Audited Valid Total: Rs 1700


class BDBMR_Filter {

    static final int FREEZE_CODE = 99999;

    static final int SKIP_CODE = 0;

    void filter(int[] arr) {
        int sum = 0;

        for (int j : arr) {
            if (j == FREEZE_CODE) {
                System.out.println("Emergency freeze triggered!");
                break;
            }

            if (j == SKIP_CODE) {
                System.out.println("Skipped canceled slip");
            } else {
                sum += j;
            }
        }

        System.out.println("Audited Valid Total: Rs " + sum);
    }

    public static void main(String[] args) {

        BDBMR_Filter Filter = new BDBMR_Filter();

        int[] arr = {500, 0, 1200, 99999, 300};

        Filter.filter(arr);
    }
}