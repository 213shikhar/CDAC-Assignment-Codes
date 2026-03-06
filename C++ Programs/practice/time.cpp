// ADD TO INHERITANCE ASSIGNMENT FILE
#include <iostream>
#include <iomanip>
using namespace std;
class Time {
public:
    void set(int h, int m, int s);
    void Increment();
    void Write() const;
    Time(int initH, int initM, int initS);
    Time();

protected:
    int hrs;
    int mins;
    int secs;
};
enum ZoneType { EST, CST, MST, PST, EDT, CDT, MDT, PDT };
// Base Class Implementation
Time::Time(int initH, int initM, int initS) {
    hrs = initH;
    mins = initM;
    secs = initS;
}
Time::Time() {
    hrs = 0;
    mins = 0;
    secs = 0;
}
void Time::set(int h, int m, int s) {
    hrs = h;
    mins = m;
    secs = s;
}
void Time::Increment() {
    secs++;
    if (secs >= 60) {
        secs = 0;
        mins++;
    }
    if (mins >= 60) {
        mins = 0;
        hrs++;
    }
    if (hrs >= 24) {
        hrs = 0;
    }
}
void Time::Write() const {
    cout << setfill('0') << setw(2) << hrs << ":"
         << setw(2) << mins << ":"
         << setw(2) << secs;
}
// Derived Class
class ExtTime : public Time {
public:
    void Set(int h, int m, int s, ZoneType timeZone);
    void Write() const; // overridden
    ExtTime(int initH, int initM, int initS, ZoneType initZone)
        : Time(initH, initM, initS) {
        zone = initZone;
    }
    ExtTime() {
        zone = EST;
    }

private:
    ZoneType zone;
};
// Correct definition
void ExtTime::Set(int h, int m, int s, ZoneType timeZone) {
    Time::set(h, m, s); // calling base class
    zone = timeZone;
}
void ExtTime::Write() const {
    string zoneString[8] =
        {"EST", "CST", "MST", "PST", "EDT", "CDT", "MDT", "PDT"};

    Time::Write();
    cout << " " << zoneString[zone] << endl;
}
int main() {
    ExtTime thisTime(8, 35, 0, PST);
    ExtTime thatTime; // default constructor
    thatTime.Write(); // 00:00:00 EST
    thatTime.Set(16, 49, 23, CDT);
    thatTime.Write(); // 16:49:23 CDT
    thisTime.Increment();
    thisTime.Increment();
    thisTime.Write(); // 08:35:02 PST
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice> ./time.exe 
00:00:00 EST
16:49:23 CDT
08:35:02 PST*/