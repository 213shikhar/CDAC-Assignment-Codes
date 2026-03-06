#include <iostream>
using namespace std;
class Volume{
    int s, l, b, hr, r, hc;
    public:
        void volCalc(int s){ // method for cube volume
            cout<<s*s*s<<endl;
        }
        void volCalc(int l, int b, int hr){ // method for cuboid volume
            cout<<l*b*hr<<endl;
        }
        void volCalc(int r, int hc){    // method for cylinder volume
            int vol;
            vol = 3.14*r*r*hc;
            cout<<vol<<endl;
        }
};
int main(){
    Volume o1;
    o1.volCalc(4);
    Volume o2;
    o2.volCalc(4, 3, 2);   
    Volume o3;
    o3.volCalc(4, 5);
}