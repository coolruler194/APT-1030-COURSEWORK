#include <iostream>
using namespace std;

int main() {
    double baseFare = 200;
    double costPerKm = 50;
    double distance;

    cout << "Enter distance: ";
    cin >> distance;

    double fare = baseFare + (distance * costPerKm);

    cout << "Total Fare: " << fare;

    return 0;
}