#include <iostream>
#include <sstream>
#include <vector>
using namespace std;

int main() {
    string command = "TRANSFER 5000 FROM A TO B IF BALANCE > 1000";
    stringstream ss(command);
    vector<string> parts;
    string word;

    while (ss >> word) {
        parts.push_back(word);
    }

    int amount = stoi(parts[1]);
    string sender = parts[3];
    string receiver = parts[5];
    int balanceLimit = stoi(parts[9]);

    int balance = 2000;

    if (balance > balanceLimit) {
        cout << "Transferred " << amount << " from " << sender << " to " << receiver;
    } else {
        cout << "Transaction Failed";
    }

    return 0;
}