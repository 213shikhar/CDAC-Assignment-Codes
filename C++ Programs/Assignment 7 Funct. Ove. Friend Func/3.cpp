#include<iostream>
using namespace std;
class PrintData{
    public:
    void display(int x){
        cout<<x<<endl;
    }
    void display(float x){
        cout<<x<<endl;
    }
    void display(string x){
        cout<<x<<endl;
    }
};
int main(){
    PrintData data;
    data.display(10);
    data.display(20.f);
    data.display(string("Shikhar"));
}