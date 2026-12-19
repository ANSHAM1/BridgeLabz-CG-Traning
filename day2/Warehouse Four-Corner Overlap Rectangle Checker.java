//8. Warehouse Four-Corner Overlap Rectangle Checker
//Scenario
//At MegaBay Storage, floor planner Sanjay verifies whether two reserved rectangular floor zones overlap on the ground map.
// Zone 1 spans bottom-left (0,0) to top-right (5,5), while Zone 2 spans (3,3) to (8,8).
// Two rectangles fail to overlap only when one sits completely left, right, above, or below the other.
//Check both zones and also report the overlapping area in square meters if they collide.
//Overlap Area: Compute overlap width = min(x2, x4) - max(x1, x3) and height = min(y2, y4) - max(y1, y3).
//Verdict: Overlap exists when width > 0 AND height > 0.

//Problem Requirement
//Detect whether two axis-aligned rectangles overlap and compute the overlap area.

//Sample Input
//Zone 1: (0,0) to (5,5) | Zone 2: (3,3) to (8,8)
//Sample Output
//Zones Overlap: Yes | Overlap Area: 4 sq.m


import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

import static java.lang.Math.max;
import static java.lang.Math.min;

class WFCOR_Checker {

    void checker(ArrayList<Integer> rec1, ArrayList<Integer> rec2) {
        double width = min(rec1.get(2), rec2.get(2)) - max(rec1.get(0), rec2.get(0));
        double height = min(rec1.get(3), rec2.get(3)) - max(rec1.get(1), rec2.get(1));

        if (height <= 0 || width <= 0) {
            System.out.println("Zones Overlap: No");
            return;
        }

        double area = height * width;

        System.out.println("Zones Overlap: Yes | Overlap Area: " + area + " sq.m");
    }

    public static void main(String[] args) {
        WFCOR_Checker checkers = new WFCOR_Checker();

        ArrayList<Integer> rec1 = new ArrayList<>(List.of(0, 0, 5, 5));
        ArrayList<Integer> rec2 = new ArrayList<>(List.of(3, 3, 8, 8));

        checkers.checker(rec1, rec2);
    }
}