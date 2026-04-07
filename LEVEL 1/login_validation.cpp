#include <iostream>
#include <string>

using namespace std;

int main() {
    string username, password;

    cout << "Enter username: ";
    cin >> username;

    cout << "Enter password: ";
    cin >> password;

    if (username == "adminKE" && password == "254Secure") {
        cout << "Access Granted" << endl;
    } else {
        cout << "Invalid Credentials" << endl;
    }

    return 0;
}
