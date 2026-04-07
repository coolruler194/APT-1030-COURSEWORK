base_fare = 200
cost_per_km = 50

distance = float(input("Enter distance: "))

fare = (lambda d: base_fare + d * cost_per_km)(distance)

print("Total Fare:", fare)