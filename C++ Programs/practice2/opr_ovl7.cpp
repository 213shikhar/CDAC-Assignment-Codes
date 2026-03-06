// Class Time has hours and minutes. Overload the ++ operator to increment time by one minute.
#include<iostream>
using namespace std;
class Time{
    int hours;
    int minutes;
    public:
        Time(int h, int m):hours(h), minutes(m){} //initializer syntax for param constr
        // ++ overloading
        Time operator ++(int){
            minutes++;
            return *this;
        }
        void displayTime(){
            cout<<hours<<"hrs "<<minutes<<" min"<<endl;
        }

};
int main(){
    Time t1(3, 17);
    t1.displayTime();
    t1++;
    t1.displayTime();
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice2> ./opr_ovl7.exe
3hrs 17 min
3hrs 18 min*/