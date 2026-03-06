// 25. Input a full name and print only the initials.
#include <iostream>
#include <sstream>
#include <string>
using namespace std;

string getInitials(string fullname) {
    stringstream ss(fullname);
    string word, initials = "";
    while (ss >> word) {
        initials += word[0];
        initials += ". ";
    }
    return initials;
}

int main() {
    string name;
    cout << "Enter full name: ";
    getline(cin, name);
    cout << "Initials: " << getInitials(name);
    return 0;
}
