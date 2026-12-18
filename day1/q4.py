# 4. Clock Angle Between Hour and Minute Hands

# Scenario
# At Heritage Clockmakers, apprentice Karan checks the accuracy of large lobby analog clocks by 
# calculating the smaller angle in degrees between the hour hand and the minute hand at any given time (such as 3:30).
# Remember the minute hand moves 6 degrees per minute, while the hour hand moves 30 degrees per hour plus 0.5 degrees per minute. 
# Report the smaller angle (0 to 180 degrees).
# Hand Positions: Hour angle = (hour % 12) * 30 + minute * 0.5; minute angle = minute * 6.
# Smaller Angle: Absolute difference between hands, subtracting from 360 if above 180.

# Problem Requirement
# Compute the smaller angle in degrees between the hour and minute hands for a given hour and minute.
# Sample Input
# Time: 3:30
# Sample Output
# Smaller Hand Angle at 3:30 -> 75.0 degrees


def parse_time(time):
    try:
        hour, minute = time.strip().split(":")

        hour = int(hour)
        minute = int(minute)

    except:
        raise ValueError("Invalid Time")

    return hour, minute

def calculate_small_angle(time):
    hour, minute = parse_time(time)

    angle_by_hour = (hour * 30) + (minute * 0.5)
    angle_by_min = minute * 6

    angle = abs(angle_by_hour - angle_by_min)

    if angle > 180:
        angle = 360 - angle

    return angle


print(calculate_small_angle("12:10"))