// A class String has a character array. Overload the == operator to compare two strings.
#include<iostream>
#include<cstring>
using namespace std;

class String1{
	int len;
	char* buffer;
	public:
	String1(){
		len=0;
		buffer = nullptr;
	}
	// param constr to put string into buffer array
	String1(const char* s){
		len = strlen(s);
		// creating an array of size len+1 to store string
		buffer = new char[len+1];
		strcpy(buffer, s);
	}
    void display(){
        cout<<buffer<<endl;
    }
    // == overloading funct
	bool operator ==(const String1 &so){
        if(buffer == nullptr || so.buffer == nullptr){
            return false;
        }
        else{
            return strcmp(buffer, so.buffer) == 0;  // returning true if the strings matched (==0) is important
        }
	}
};
int main(){
	String1 s1("shikhar");
    s1.display();
	String1 s2("hello");
    s2.display();
	if(s1==s2){
        cout<<"matched"<<endl;
    }
    else{
        cout<<"not matched"<<endl;
    }
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice2> ./opr_ovl3.exe
shikhar
hello
not matched

PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice2> ./opr_ovl3.exe
shikhar
shikhar
matched*/