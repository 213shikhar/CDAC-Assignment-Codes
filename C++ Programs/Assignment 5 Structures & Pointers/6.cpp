#include <iostream>
using namespace std;
struct Date {
    int d,m,y;
};
bool isLeap(int y) {
    return (y%400==0) || (y%4==0 && y%100!=0);
}
int main() {
    Date dt;
    cout << "Enter day month year: ";
    cin >> dt.d >> dt.m >> dt.y;
    int mdays[]={0,31,28,31,30,31,30,31,31,30,31,30,31};
    if(isLeap(dt.y)) mdays[2]=29;
    if(dt.m>=1 && dt.m<=12 && dt.d>=1 && dt.d<=mdays[dt.m])
        cout << "Valid date";
    else
        cout << "Invalid date";
    return 0;
}