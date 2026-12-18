# 2. Freight Cargo Multi-Zone Distance and Hazard Tariff

# Scenario

# At Continental Haulage, dispatchers price shipments using 
# destination zone ('N' = North Rs 12/kg, 'S' = South Rs 15/kg, 'E' = East Rs 18/kg, 'W' = West Rs 14/kg). 

# Shipments weighing over 50 kg carry a 10% heavy-load handling fee, and hazardous cargo adds a flat Rs 500.00 safety escort surcharge. 
# Finally, priority overnight service multiplies the combined charge by 1.25.

# Calculate the full tariff for a 60 kg hazardous priority shipment heading to Zone 'E'.
# Zone Base: Multiply weight by zone rate (N:12, S:15, E:18, W:14).
# Surcharges: Add 10% of base if weight > 50 kg, then add Rs 500.00 if hazardous.
# Priority Multiplier: Multiply combined total by 1.25 when overnight priority is selected.

# Problem Requirement
# Compute total freight charge combining zone rate, heavy-load fee, hazard escort fee, and priority multiplier.
# Sample Input
# Zone: 'E' | Weight: 60 kg | Hazardous: Yes | Priority: Yes
# Sample Output
# Zone Base Charge  : Rs 1080.00 Heavy Fee (10%)   : Rs 108.00 Hazard Escort Fee : Rs 500.00 Priority Total    : Rs 2110.00


def calculate_freight_tariff(zone, weight, hazardous, priority):
    zone_rates = {'N': 12, 'S': 15, 'E': 18, 'W': 14}

    if zone not in zone_rates:
        raise ValueError("Invalid zone. Choose from 'N', 'S', 'E', or 'W'.")

    base_charge = weight * zone_rates[zone]

    heavy_fee = 0.0
    if weight > 50:
        heavy_fee = base_charge * 0.10

    hazard_fee = 500.0 if hazardous else 0.0

    total_before_priority = base_charge + heavy_fee + hazard_fee

    priority_multiplier = 1.25 if priority else 1.0
    total_charge = total_before_priority * priority_multiplier

    return base_charge, heavy_fee, hazard_fee, total_charge


print(calculate_freight_tariff('E', 60, True, True))