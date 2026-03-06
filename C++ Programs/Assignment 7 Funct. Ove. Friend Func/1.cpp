#include<iostream>
using namespace std;
class Calculator {
    public:
    int add(int x, int y) {
        return x + y;
    }
    float add(float x, float y) {
        return x + y;
    }
    int add( int x, int y, int z) {
        return x + y + z;
    }
};
int main() {
    Calculator calc;
    cout<<calc.add(3,4)<<endl;
    cout<<calc.add(3,4, 8)<<endl;
    cout<<calc.add(3.7f,4.1f)<<endl;
}
