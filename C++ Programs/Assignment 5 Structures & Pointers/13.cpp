#include <iostream>
using namespace std;
int main() {
    char str[100]; cout << "Enter string: "; cin >> str;
    char *p=str; int count=0;
    while(*p) {
        char ch=*p;
        if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||
           ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') count++;
        p++;
    }
    cout << "Vowels: " << count;
    return 0;
}