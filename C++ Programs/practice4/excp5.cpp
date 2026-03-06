#include<iostream>
using namespace std;
int main(){
	int marks;
	cout<<"enter marks: ";
    cin>>marks;
	
	try{
		if(marks < 0 || marks > 100){
			throw runtime_error("invalid input");
		}
	}
	catch (runtime_error &e){
		cout<<"exception occured: "<<e.what()<<endl;
	}

	cout<<"program finished successfully"<<endl;
	return 0;
}