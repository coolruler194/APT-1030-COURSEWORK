def checkAccess(role):
    if role != "Doctor":
        raise Exception("Access Denied")
    return "Access Granted"

try:
    role = input("Enter role: ")
    print(checkAccess(role))
except Exception as e:
    print(e)