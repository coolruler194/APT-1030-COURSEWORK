name = input("Enter name: ")
member_id = input("Enter ID: ")

total = 0
for i in range(6):
    contribution = float(input(f"Month {i+1} contribution: "))
    total += contribution

print("Total Savings:", total)