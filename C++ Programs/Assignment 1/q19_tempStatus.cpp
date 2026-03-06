// /*19.	A temperature app:
// •	<0°C → Freezing
// •	0–15°C → Cold
// •	16–30°C → Moderate
// •	30°C → Hot
// */
// #include <iostream>
// using namespace std;
// // int main() {
// //     int temp;
// //     while (true) {
// //         cout << "\nEnter temperature in Celsius units: ";
// //         cin >> temp;
// //         if (temp<0) {
// //             cout << "Freezing";
// //         }
// //         else if (temp>=0 && temp<=15){
// //             cout << "Cold";
// //         }
// //         else if (temp>=16 && temp<=30) {
// //             cout << "Moderate";
// //         }
// //         else {
// //             cout << "Hot";
// //         }
// //     }
// //     return 0;
// // }

// Q20
#include <iostream>
using namespace std;

int main() {
    int marks, attendance;
    while (true) {
        cout << "Enter marks: ";
        cin >> marks;
        cout << "Enter attendance percentage: ";
        cin >> attendance;
        if (marks >= 90 && attendance >= 75) {
            cout << "Eligible for Scholarship" << endl;
        } else {
            cout << "Not Eligible for Scholarship" << endl;
        }
    }
    return 0;
}
