// Take two integers from the user. If the second number is negative, throw an exception and handle it.
#include<iostream>
using namespace std;
int main(){
	int n1, n2;
	cout<<"enter number 1: "<<endl;
	cin>>n1;
	cout<<"enter number 2: "<<endl;
	cin>>n2;
	
	try{
		if(n1 <0 || n2 < 0){
		throw runtime_error("there is a negative num.");
	}
	cout<<n1<<endl;
	cout<<n2<<endl;
	}
catch(runtime_error &e){
	cout<<"exception occered: "<<e.what()<<endl;	
}
cout<<"program finished"<<endl;
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice4> ./excp3.exe
enter number 1: 
5 
enter number 2: 
-9
exception occered: there is a negative num.
program finished*/