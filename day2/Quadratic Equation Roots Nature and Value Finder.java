//6. Quadratic Equation Roots Nature and Value Finder

//Scenario
//Engineering tutor Kabir checks quick quadratic test problems of the form ax^2 + bx + c = 0 (like a=1, b=-5, c=6).
// Computing the discriminant (b*b - 4*a*c) immediately tells whether two distinct real roots exist (> 0),
// one repeated real root exists (== 0), or no real roots exist (< 0).
//Compute and print the discriminant, root nature, and exact real roots to two decimal places when available.
//1. Discriminant: D = b*b - 4*a*c (with a != 0).
//2. Cases: D > 0 prints two roots; D == 0 prints one repeated root; D < 0 prints 'Complex (No Real Roots)'.

//Problem Requirement
//Classify the roots of a quadratic equation using its discriminant and display real root values when they exist.
//Sample Input
//
//
//Coefficients: a = 1, b = -5, c = 6
//Sample Output
//
//
//Discriminant: 1.00 | Nature: Two Real Roots
//Root 1: 3.00 | Root 2: 2.00


import static java.lang.Math.sqrt;

class QERNV_Finder {

    void find_roots(float a, float b, float c) {
        float discriminant = b*b - 4*a*c;

        String nature = "Complex (No Real Roots)";

        float root1 = 0;
        float root2 = 0;

        if (discriminant == 0 ) {
            nature = "One Repeated Real Root";

            root1 = (float) -b /(2*a);

            System.out.println("Discriminant: " + discriminant + " | Nature: " + nature + '\n' +
                    "Root 1: " + root1 + " | Root 2: " + root1);
        }
        else if (discriminant > 0) {
            nature = "Two Distinct Real Roots";

            root1 = (float) ((-b + sqrt(discriminant)) / (2*a));
            root2 = (float) (-b - sqrt(discriminant)) / (2*a);

            System.out.println("Discriminant: " + discriminant + " | Nature: " + nature + '\n' +
                    "Root 1: " + root1 + " | Root 2: " + root2);
        }

        else {
            System.out.println("Discriminant: " + discriminant + " | Nature: " + nature);
        }
    }

    public static void main(String[] args) {
        float a = 1;
        float b = -5;
        float c = 6;

        QERNV_Finder finder = new QERNV_Finder();

        finder.find_roots(a, b, c);

//        find_roots(a, b, c);
    }
}