#include<iostream>
#include<cstring>

using namespace std;

class String1{
    int len;
    char* buffer;

    public:
        String1(){  // default constructor, value assigned
            len = 0;
            buffer = nullptr;
            cout << "Default constructor called." << endl;
        }

        String1(const char* s){ // param constr
            len=strlen(s);  // finding length of s
            buffer = new char[len + 1]; // allocating memo in heap
            strcpy(buffer, s); // copying the characters from the source string into the buffer
            cout << "Parameterized constructor called for: " << buffer << endl;
        } // here a deep copy is performed

        String1(const String1& s1){
            len = s1.len; // putting len in copy constr
            if(s1.buffer){
                buffer = new char[len+1];
                strcpy(buffer, s1.buffer);
            }
            cout<<"copy constructor is called: "<<endl;
        }

        
        // display function to show string
        void display() const {
            if(buffer){
                cout << "String: " << buffer << ", Length: " << len << endl;
            }
            else{
                cout << "String is empty." << endl;
            }
        }
        // // destructor
        // ~String1(){
        //     cout<<"Destructor is called"<<endl;
        //     if(buffer){
        //         delete[] buffer;
        //         buffer=nullptr;
        //     }
        // }
};

int main(){
    String1 o1, o2;
    o1.display(); // for default constructor

    o2 = "Shikhar"; // for parameterize constr
    o2.display();

    String1 o3(o2); // for copy construct.
    o3.display();
}