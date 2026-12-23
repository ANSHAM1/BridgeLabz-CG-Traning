//5. Daily Profit Best Unbroken Streak Total
//Scenario
//Shop owner Harish records daily net profit/loss across 8 bumpy days: [-2, 1, -3, 4, -1, 2, 1, -5] hundreds.
// He wants to know the highest combined total earned across any single unbroken run of consecutive days.
//Track current streak sum resetting to current day whenever adding yesterday makes things worse, keeping the all-time best streak seen.
//        1. Extend or Restart: Choose max(current day alone, running streak + current day).
//        2. Peak Total: Save and print the maximum unbroken streak total.
//Problem Requirement
//Find the largest sum earned across any contiguous stretch of daily profit/loss entries.
//Sample Input
//
//
//Daily Profit/Loss: [-2, 1, -3, 4, -1, 2, 1, -5]
//Sample Output
//
//
//Best Unbroken Streak Total: 6


class DPBU_Streak_Total {

    void streakTotal(int[] arr) {

        int max_streak_total = 0;
        int cur_streak_total = 0;

        for (int j : arr) {

            if (cur_streak_total < 0) {
                cur_streak_total = j;
            }
            else {
                cur_streak_total += j;
            }

            max_streak_total = Math.max(max_streak_total, cur_streak_total);
        }

        System.out.println(max_streak_total);
    }

    public static void main(String[] args) {

        DPBU_Streak_Total StreakTotal = new DPBU_Streak_Total();

        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5};

        StreakTotal.streakTotal(arr);
    }
}