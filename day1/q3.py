# 3. Calendar Next-Day Date Rollover Calculator

# Scenario

# Before sending scheduled reminder letters at Meridian Bank, clerk Vikram checks what tomorrow's exact calendar date will be from any given day, month, 
# and year—correctly rolling over 30-day months, 31-day months, leap-year February (29 days vs 28 days), and December 31 into January 1 of the next year.
# Compute tomorrow's exact date starting from 28-02-2024 and verify it rolls smoothly to 29-02-2024.
# Month Length Rule: Handle 31-day months, 30-day months, and leap-aware February.
# Year Rollover: December 31 moves to 01-01 of (year + 1).

# Problem Requirement
# Calculate the exact next calendar date accounting for month lengths, leap years, and year rollover.
# Sample Input
# Current Date: 28-02-2024
# Sample Output
# Next Date: 29-02-2024

days_in_month = {
    1: 31,
    2: 28,
    3: 31,
    4: 30,
    5: 31,
    6: 30,
    7: 31,
    8: 31,
    9: 30,
    10: 31,
    11: 30,
    12: 31
}

def is_leap_year(year):
    return year % 4 == 0

def parse_date(date):
    ldate = date.strip().split("-")

    if len(ldate) != 3:
        raise ValueError("Invalid Date")

    for i in ldate:
        if not i.isalnum():
            raise ValueError("Invalid Date")

    day, month, year = int(ldate[0]), int(ldate[1]), int(ldate[2])
        

    if day < 1 or day > days_in_month[month] or month < 1 or month > 12 or year < 1:
        raise ValueError("Invalid Date")

    return day, month, year

def next_day(date):
    day, month, year = parse_date(date)

    if month == 2 and is_leap_year(year):
        days_in_month[2] = 29
    else:
        days_in_month[2] = 28

    if day < days_in_month[month]:
        day = day + 1

    elif day == days_in_month[month] and month < 12:
        day = 1
        month = month + 1

    elif day == days_in_month[month] and month == 12:
        day = 1
        month = 1
        year = year + 1

    return "-".join([str(day), str(month), str(year)])
    

current_date = "28-02-2024"

print(next_day(current_date))