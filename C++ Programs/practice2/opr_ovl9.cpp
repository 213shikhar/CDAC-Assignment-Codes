// Define a class Marks with subject scores. Overload the += operator to update total marks when new marks are added.
#include<iostream>
using namespace std;
class Marks{
    int total;
    public:
        Marks(int m = 0){
            total=m;
        }
        // += overloading
        Marks operator +=(const Marks &mo){
            this->total+=mo.total;
            return *this;
        }
        void display(){
            cout<<"total marks: "<<total<<endl;
        }
};
int main(){
    Marks m1(89);
    Marks m2(78);
    m1.display();
    m2+=m1;
    m2.display();   // 78 + 89
    Marks m3(92);
    m3+=m2+=m1;
    m3.display(); // 92 + 78 + 89
    return 0;
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice2> ./opr_ovl9.exe 
total marks: 89
total marks: 167
total marks: 348*/