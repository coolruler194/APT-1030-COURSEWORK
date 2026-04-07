def calculate_claim(amount):
    return amount * 0.9  # deduct 10%

name = input("Enter patient name: ")
policy_number = input("Enter policy number: ")
amount = float(input("Enter claim amount: "))

claim = calculate_claim(amount)

print("Patient:", name)
print("Policy Number:", policy_number)
print("Claim Amount:", claim)