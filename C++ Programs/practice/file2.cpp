# include<iostream>
using namespace std;

// class Library{
//     string StuName;
//     string author;
//     static int bookCount;
//     bool avail;
//     public:
//         Library();
//         void avail(){
//             if(avail){
//                 cout<<"Book is available!"<<endl;
//             }
//             else{
//                 cout<<"Not available"<<endl;
//             }
//         }

//         void issueBook(){
//             if(avail){
//                 cout<<"available"<<endl;
//                 // bookCount--;
//             }
//         }

//         void returnBook(){
//             // bookCount++;
//         }
// };

int main(){
    int bc;
    string bn[bc];
    cout<<"Enter number of books: "<<endl;
    cin>>bc;

    cout<<"Enter book names: ";
    for(int i = 0; i<bc; i++){
        cin>>bn[i];   
    }

    cout<<"Books are: ";
    for(int i = 0; i<bc; i++){
        cout<<bn[i]<<endl;
    }
    
}