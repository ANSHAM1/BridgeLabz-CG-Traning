//9. Smart Thermostat Seasonal Energy Mode Selector
//Scenario
//At GreenTower Offices, the facility panel selects an air-conditioning mode from season ('S' Summer, 'W' Winter) and
// current room temperature in Celsius. In Summer: >28 C triggers 'High Cool', 23-28 C triggers 'Eco Cool', <23 C triggers 'Fan Only'.
// In Winter: <16 C triggers 'High Heat', 16-22 C triggers 'Eco Heat', >22 C triggers 'Fan Only'.
//Determine the active mode for Summer at 26 C and display recommended target temperature.
//Season Choice: Branch cleanly on 'S' vs 'W'.
//Temp Thresholds: Apply matching cooling/heating bands and display active mode.

//Problem Requirement
//Select the thermostat operating mode from season letter and indoor temperature.

//Sample Input
//Season: 'S' (Summer) | Room Temp: 26 C
//Sample Output
//Season: Summer | Temp: 26 C -> Mode: Eco Cool


class STSEM_Selector {

    void selector(char season, double room_temp) {

        if (season != 'S' && season != 'W') throw new RuntimeException("Invalid Season");

        String Season;
        String Mode;

        if (season == 'S') {

            Season = "Summer";

            if (room_temp > 28) Mode = "High Cool";
            else if (room_temp > 22) Mode = "Eco Cool";
            else Mode = "Fan Only";
        }

        else {

            Season = "Winter";

            if (room_temp < 16) Mode = "High Heat";
            else if (room_temp < 22) Mode = "Eco Heat";
            else Mode = "Fan Only";
        }

        System.out.println("Season: " + Season + " | Temp: " + room_temp + " C -> Mode: " + Mode);
    }

    public static void main(String[] args) {

        STSEM_Selector Selector = new STSEM_Selector();

        Selector.selector('S', 26);
    }
}