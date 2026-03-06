// A restaurant menu system where the user enters a choice: 1 → Pizza, 2 → Burger, 3 → Pasta, 4 → Exit. Use a switch case to print the selected item and price.
#include<iostream>
using namespace std;
int main(){
    int choice;
    while(true){
        cout << "Enter choice (1: Pizza, 2: Burger, 3: Pasta, 4: Exit): ";
        cin >> choice;
        switch(choice){
            case 1: cout << "Pizza - Rs. 200\n"; break;
            case 2: cout << "Burger - Rs. 100\n"; break;
            case 3: cout << "Pasta - Rs. 150\n"; break;
            case 4: return 0;
            default: cout << "Invalid choice\n";
        }
    }
    return 0;
}