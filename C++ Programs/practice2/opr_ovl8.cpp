// Create a class Vector with x, y, z components. Overload the - operator to subtract two vectors.
#include<iostream>
using namespace std;
class Vector{
    int x, y, z;
    public:
    Vector(){
        x=2;
        y=7;
        z=-3;
    }
    Vector(int a, int b, int c):x(a), y(b), z(c){}
    Vector operator -(const Vector &v){
        Vector t;
        t.x = x-v.x;
        t.y = y-v.y;
        t.z = z-v.z;
        return t;
    }
    void displayVector(){
        cout<<x<<"i, "<<y<<"j, "<<z<<"k"<<endl;
    }

};
int main(){
    Vector v1;
    Vector v2(5, -8, -4);
    v1.displayVector();
    v2.displayVector();
    Vector v3;
    v3=v1-v2;
    v3.displayVector();
    return 0;
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice2> ./opr_ovl8.exe
2i, 7j, -3k
5i, -8j, -4k
-3i, 15j, 1k*/