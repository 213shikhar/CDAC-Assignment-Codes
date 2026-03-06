// FRIEND FUNCTION EXAMPLE
#include<iostream>
using namespace std;

class dist2;
class dist1{
    int meter;
    int cms;

    public:
        dist1(){
            meter = 8;
            cms = 3;
        }
        void display(){
            cout<<meter<<"m and "<<cms<<"cm"<<endl;
        }

        friend void add(dist1, dist2);
};

class dist2{
    int feet;
    int inches;

    public:
        dist2(){
            feet = 1;
            inches = 23;
        }
        void display(){
            cout<<feet<<"' and "<<inches<<"''"<<endl;
        }
        
        friend void add(dist1, dist2);
};

void add(dist1 o1, dist2 o2){
    int i = o1.meter + o2.feet;
    int j = o1.cms + o2.inches;

    cout<<i<<endl;
    cout<<j<<endl;
}

int main(){
    dist1 o1;
    dist2 o2;
    add(o1, o2);
}