//8. Number Line Longest Consecutive Run Spotter
//Scenario
//Race coordinator Vikram receives mixed finish-badge numbers ([100, 4, 200, 1, 3, 2])
// and looks for the length of the longest consecutive whole-number run (here 1, 2, 3, 4 gives length 4).
//Sort or inspect neighbors in place and count consecutive +1 steps (ignoring duplicates) to print the longest run length.
//        1. Ignore Duplicates: Repeated equal values do not break or inflate a streak.
//        2. Output: Print longest consecutive whole-number sequence length.
//        Problem Requirement
//Find the longest unbroken consecutive whole-number sequence length inside an unsorted list.
//        Sample Input
//
//
//Badge Numbers: [100, 4, 200, 1, 3, 2]
//Sample Output
//
//
//Longest Consecutive Run Length: 4


import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

class NLLC_Run_Spotter {

    void runSpotterSorting(int[] arr) {
        Arrays.sort(arr);

        int highest_streak = 1;
        int current_streak = 1;

        for (int i=1; i<arr.length; i++) {
            if (arr[i] == arr[i-1] + 1)
                current_streak++;
            else {
                highest_streak = Math.max(highest_streak, current_streak);
                current_streak = 1;
            }
        }

        System.out.println(highest_streak);
    }

    void runSpotter(int[] arr) {

        HashSet<Integer> set = new HashSet<>();
        for (int num : arr) {
            set.add(num);
        }

        int longestRun = 0;

        for (int num : set) {
            if (!set.contains(num - 1)) {
                int currentNum = num;
                int currentRun = 1;

                while (set.contains(currentNum + 1)) {
                    currentNum++;
                    currentRun++;
                }

                longestRun = Math.max(longestRun, currentRun);
            }
        }

        System.out.println(longestRun);
    }

    public static void main(String[] args) {
        NLLC_Run_Spotter Spotter = new NLLC_Run_Spotter();

        int[] arr = {100, 4, 200, 1, 3, 2};

//        Spotter.runSpotterSorting(arr);

        Spotter.runSpotter(arr);
    }
}