// Write a program that throws different exceptions: integer, character, and string. Handle them using multiple catch blocks.
#include<iostream>
using namespace std;
int main(){
	try{
		int ch;
		cout<<"enter choice (1. int, 2. str, 3. char): ";
		cin>>ch;
		if(ch==1){
			throw 404; // an integer exception
		}
		if(ch==2){
			throw string("shikhar sharma"); // a string exception
		}
		if(ch==3){
			throw 'S'; // a char array
		}
    }
		catch(int e){
			cout<<"an int exception: "<<e<<endl;
		}
		catch(string &e){
			cout<<"a string exception: "<<e<<endl;
		}
		catch(char e){
			cout<<"a char exception: "<<e<<endl;
		}
	cout<<"program finished"<<endl;
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice4> ./excp4.exe
enter choice (1. int, 2. str, 3. char): 2
a string exception: shikhar sharma
program finished*/