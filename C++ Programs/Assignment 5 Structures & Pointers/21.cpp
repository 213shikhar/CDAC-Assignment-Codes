#include <cstring>
#include <iostream>
using namespace std;

int main() {
    char str[10];
    cin >> str;

    char *p = str+strlen(str)-1;
    while (p>=str) {
        cout<<*p;
        p--;
    }
    return 0;
}