// Create a base class Account with a virtual function withdraw(). Derive classes SavingsAccount and CurrentAccount and override the withdraw() function with specific rules.
#include<iostream>
using namespace std;
class Account{
	public:
    int amount;
	virtual void withdraw(){
		cout<<"this is a base class withdraw()"<<endl;
	}
};
class SavingsAccount:public Account{
	double sbal;
	public:
	int dlimitS;
	SavingsAccount(){
		sbal = 10000;
		dlimitS = 5000;
		amount=2000;
	}
	void withdraw(){
		if(amount>dlimitS){
			cout<<"Can not withdraw more than "<<dlimitS<<" your amount "
            <<amount<<" not withdrawn from current"<<endl;
		}
		else{
			cout<<amount<<" amount withdrawn from savings"<<endl;
		}
	}
	
};
class CurrentAccount:public Account{
	double cbal;
    int dlimitC;
	public:
	CurrentAccount(){
		cbal=210000;
		dlimitC=7000;
		amount=12000;
	}
	void withdraw(){
		if(amount>dlimitC){
			cout<<"Can not withdraw more than "<<dlimitC<<" your amount "
            <<amount<<" not withdrawn from current"<<endl;
		}
		else{
			cout<<amount<<" amount withdrawn from current"<<endl;
		}
	}
};
int main(){
	Account *a1 = new SavingsAccount();
	Account *a2 = new CurrentAccount();
	
	a1 -> withdraw();
	a2 -> withdraw();
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice3> ./runPoly3.exe
2000 amount withdrawn from savings
Can not withdraw more than 7000 your amount 12000 not withdrawn from current*/