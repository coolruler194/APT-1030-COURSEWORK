command = "TRANSFER 5000 FROM A TO B IF BALANCE > 1000"

parts = command.split()

amount = int(parts[1])
sender = parts[3]
receiver = parts[5]
balance_limit = int(parts[-1])

balance = 2000  # example balance

if balance > balance_limit:
    print(f"Transferred {amount} from {sender} to {receiver}")
else:
    print("Transaction Failed: Insufficient Balance")