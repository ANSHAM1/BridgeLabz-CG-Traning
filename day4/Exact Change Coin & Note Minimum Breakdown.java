//13. Exact Change Coin & Note Minimum Breakdown
//        Scenario
//At Central Metro Vending, customers insert large notes and expect exact change in the fewest Indian notes/coins
// from Rs 500, 200, 100, 50, 20, 10, 5, 2, and 1.
//Compute change owed when a passenger pays Rs 2000 for a Rs 637 ticket and display the count of each note and coin handed back.
//        1. Change Owed: Paid amount minus ticket fare.
//2. Greedy Division: Divide and take remainder sequentially from Rs 500 down to Re 1.
//Problem Requirement
//Calculate exact change from Rs 2000 minus Rs 637 broken into standard Rupee denominations.
//        Sample Input
//
//
//Paid: Rs 2000 | Ticket Fare: Rs 637
//Sample Output
//
//
//Change Owed: Rs 1363
//        500x2 | 200x1 | 100x1 | 50x1 | 10x1 | 2x1 | 1x1



import java.util.ArrayList;
import java.util.List;

class ECCNM_Breakdown {

    final ArrayList<Integer> exchange = new ArrayList<>(List.of(500, 200, 100, 50, 20, 10, 5, 2, 1));

    void moneyBreakdown(int paid, int fare) {

        int rem = paid - fare;

        if (rem < 0) throw new RuntimeException("Pay more than fare");

        ArrayList<Integer> count = new ArrayList<>();

        int i=0;
        while (rem > 0 && i < exchange.size()) {

            count.add(rem / exchange.get(i));

            rem %= exchange.get(i);

            i++;
        }

        System.out.println("//Change Owed: Rs " + (paid - fare));

        for (int j=0; j<count.size(); j++) {
            if (count.get(j) != 0) {
                System.out.print(exchange.get(j) + "x" + count.get(j));

                if (j != count.size() - 1)
                    System.out.print(" | ");
            }
        }
    }

    public static void main(String[] args) {
        ECCNM_Breakdown Breakdown = new ECCNM_Breakdown();

        Breakdown.moneyBreakdown(2000, 637);
    }
}
