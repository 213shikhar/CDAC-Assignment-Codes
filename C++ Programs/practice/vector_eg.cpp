#include<iostream>
using namespace std;
template <class T>
class Vector1{
    T* v;
    int size;
    public:
        // param constr
        Vector1(int m){
            v = new T[size=m];
            for(int i=0; i<size; i++){
                v[i] = 0;   // initializing all elements to 0
            }
        }
        // copying elements from a[i] -> v[i]
        Vector1(T *a, int m){
            v=new T[size=m];
            for(int i=0; i<size; i++){
                v[i] =a[i];
            }
        }
        ~Vector1(){
            delete[] v;
        }

        T operator*(const T &y) const{
            T sum = 0;
            for(int i=0; i<size; i++){
                sum += v[i]*y.v[i];
            }
            return sum;
        }
};

int main(){
    Vector1<int> vo(5);
    int arr[3] = {23, 18, 33};
    Vector1<int> vo2(arr, 3);
}