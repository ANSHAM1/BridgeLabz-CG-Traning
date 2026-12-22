//14. Train Arrival 24-Hour Time Addition With Day Wrap
//Scenario
//Station announcer Meera adds a train's travel duration (in minutes) onto its departure time (24-hour HH and MM)
// to announce the exact arrival clock time and note how many days later it arrives.
//Starting at 22:45 with a 195-minute journey, compute exact arrival day offset and HH:MM.
//1. Convert to Total Minutes: (hour * 60 + minute) + duration.
//2. Wrap Days: Days ahead = total / 1440; remaining minutes split back into HH and MM.
//Problem Requirement
//Add travel minutes onto a 24-hour departure time and compute arrival time and day rollover.
//Sample Input
//
//
//Departure: 22:45 | Travel Duration: 195 minutes
//Sample Output
//
//
//Arrival Time: 02:00 (+1 day)


class TATA_DayWrap {

    void dayWrapper(String departure, int duration) {

        String[] format = departure.strip().split(":");

        int days = duration / 1440;
        int rem = duration % 1440;

        int hours = (rem + Integer.parseInt(format[1])) / 60;

        int new_min = (rem + Integer.parseInt(format[1])) % 60;
        int new_hour = (Integer.parseInt(format[0]) + hours) % 24;

        days += (Integer.parseInt(format[0]) + hours) / 24;

        System.out.println("Arrival Time: " + String.format("%02d", new_hour) + ":" + String.format("%02d", new_min) + " (+" + days + " day)");
    }

    public static void main(String[] args) {
        TATA_DayWrap DayWrapper = new TATA_DayWrap();

        DayWrapper.dayWrapper("22:45", 195);
    }
}