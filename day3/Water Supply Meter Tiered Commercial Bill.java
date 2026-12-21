//12. Water Supply Meter Tiered Commercial Bill
//Scenario
//CityWater bills shops in kiloliters: 0-20 kL @ Rs 15, 21-50 kL @ Rs 28, above 50 kL @ Rs 42.
// Shops using under 15 kL earn a Rs 100 conservation rebate; shops exceeding 60 kL pay a 12% water-stress levy on the usage charge.
//Calculate the bill for a restaurant consuming 65 kL for the current month.
//1. Progressive Slabs: First 20 @ Rs 15, next 30 @ Rs 28, remainder @ Rs 42.
//        2. Rebate / Levy: Under 15 kL deducts Rs 100; above 60 kL adds 12% levy on usage charge.
//Problem Requirement
//Compute a commercial water bill across three progressive slabs plus rebate or high-usage levy.
//Sample Input
//
//
//Usage: 65 kL
//Sample Output
//
//
//
//Usage Charge: Rs 1770.00 | Levy (12%): Rs 212.40 | Total: Rs 1982.40


import java.util.ArrayList;
import java.util.List;

class WSMTC_Bill {

    ArrayList<Integer> slab_prices = new ArrayList<>(List.of(15, 28, 42));

    void bill(int usage) {

        if (usage < 0) throw new RuntimeException("Usage can not be in Negative");

        ArrayList<Integer> slabs;

        if (usage > 50) slabs = new ArrayList<>(List.of(20,30, usage - 50));
        else if (usage > 20) slabs = new ArrayList<>(List.of(20, usage - 20));
        else slabs = new ArrayList<>(List.of(usage));

        double amount = 0;
        for (int i=0; i < slabs.size(); i++) {
            amount += slabs.get(i) * slab_prices.get(i);
        }

        if (usage <= 15) {
            System.out.println("Usage Charge: Rs " + amount +
                    " | Conservation Rebate : Rs 100.00 | Total: Rs " + (amount - 100));
        }

        if (usage > 60) {
            double levy = amount * 0.12;

            System.out.println("Usage Charge: Rs " + amount +
                    " | Levy (12%): Rs " + levy + " | Total: Rs " + (amount + levy));
        }
    }

    public static void main(String[] args) {
        WSMTC_Bill Bill = new WSMTC_Bill();

        Bill.bill(65);
    }
}