//7. Stock Price Single Buy-Then-Sell Best Profit
//        Scenario
//Investor Neha reviews daily share prices across 6 trading days ([70, 15, 50, 30, 65, 40]). She may buy on one day and sell strictly on a later
// day to earn the largest single-trade profit possible (or 0 if prices only drop).
//Track the lowest buying price seen so far as you step forward and compare today's potential sale profit against the best seen.
//        1. Buy Before Sell: Always update minimum price seen strictly up to today.
//2. Output: Print best profit and buy/sell prices.
//Problem Requirement
//Find the maximum profit from one buy followed by one later sell across 6 daily prices.
//Sample Input
//
//
//Daily Prices (Rs): [70, 15, 50, 30, 65, 40]
//Sample Output
//
//
//Best Trade Profit: Rs 50 (Buy @ Rs 15, Sell @ Rs 65)



class SPS_BTS_Best_Profit {

    void bestProfit(int[] arr) {
        int max_profit = 0;

        int min_price = arr[0];

        for (int i=1; i<arr.length; i++) {
            if (arr[i] < min_price)
                min_price = arr[i];
            else
                max_profit = Math.max(max_profit, arr[i] - min_price);
        }

        System.out.println("Best Trade Profit: Rs " + max_profit +
                " (Buy @ Rs " + min_price + ", Sell @ Rs " + (max_profit + min_price) + ")");
    }

    public static void main(String[] args) {
        SPS_BTS_Best_Profit BestProfit = new SPS_BTS_Best_Profit();

        int[] arr = {70, 15, 50, 30, 65, 40};

        BestProfit.bestProfit(arr);
    }
}