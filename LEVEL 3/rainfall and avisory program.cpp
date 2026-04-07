#include <iostream>
#include <string>
std::string getAdvisory(double rainfall, double temp) {
if (rainfall < 200) {
return "Irrigation Required";
} else if (rainfall >= 200 && temp > 30) {
return "Monitor Soil";
} else {
return "Normal Conditions";
}
}