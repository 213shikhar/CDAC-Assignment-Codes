#include <iostream>
using namespace std;
int main() {
    char s1[100], s2[100]; cout << "Enter string: "; cin >> s1;
    char *p=s1, *q=s2;
    while(*p){ *q=*p; p++; q++; }
    *q='\0';
    cout << "Copied: " << s2;
    return 0;
}