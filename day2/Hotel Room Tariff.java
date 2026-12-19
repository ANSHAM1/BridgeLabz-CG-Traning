//7. Hotel Room Tariff With Season, Weekend & Breakfast Rules
//Scenario
//At LakeView Resort, room types charge nightly base rates: 'S' Standard Rs 2500, 'D' Deluxe Rs 4000, and 'U' Suite Rs 7000.
// Peak-season bookings add 25% onto base, weekend nights add Rs 500 per night, and optional breakfast adds Rs 350 per night.
//Estimate the 3-night total bill for a Peak-season Weekend Deluxe room with breakfast.
//        1. Base & Season: Apply 25% peak uplift directly onto the base nightly rate.
//        2. Per-Night Extras: Add Rs 500 weekend fee and Rs 350 breakfast fee per night, then multiply by total nights.
//Problem Requirement
//Compute total multi-night hotel charges combining room tier, season uplift, weekend fee, and breakfast add-on.
//        Sample Input
//
//
//Room: 'D' | Nights: 3 | Peak Season: Yes | Weekend: Yes | Breakfast: Yes
//Sample Output
//
//
//Nightly Rate : Rs 5850.00 3-Night Total: Rs 17550.00


import java.util.HashMap;
import java.util.Map;

class Hotel_Room_Tariff {

    private static final Map<Character, Integer> room_type = new HashMap<>();

    void tariff(char room, int nights, boolean peak, boolean weekend, boolean breakfast) {

        double price = room_type.get(room);

        if (peak) price *= 1.25;

        if (weekend) price += 500;

        if (breakfast) price += 350;

        System.out.println("Nightly Rate : Rs " + price + " | 3-Night Total: Rs " + price * nights);
    }

    public static void main(String[] args) {
        room_type.put('S', 2500);
        room_type.put('D', 4000);
        room_type.put('U', 7000);

        Hotel_Room_Tariff tariffs = new Hotel_Room_Tariff();
        tariffs.tariff('D', 3, true, true, true);
    }
}