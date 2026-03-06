// Create a class Book with price. Overload the < operator to compare book prices.
#include<iostream>
using namespace std;
class Book{
    int price;
        public:
            Book(){
                price=90;
            }
            Book(int p):price(p){}
            // < overloading
            bool operator <(const Book &b){
                return price<b.price;
            }
};
int main(){
    Book b1;
    Book b2(89);
    if(b1<b2){
        cout<<"b1 is cheaper than b2"<<endl;
    }
    else{
        cout<<"b1 is not cheaper than b2"<<endl;
    }
    return 0;
}

/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice2> ./opr_ovl10.exe
b1 is not cheaper than b2*/