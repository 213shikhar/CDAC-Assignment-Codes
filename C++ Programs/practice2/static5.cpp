// A class Library maintains static member totalBooks. Write a function to update whenever a book is issued or returned.
#include<iostream>
using namespace std;
class Library{
	static int totalBooks;
	public:
	Library()=default;
	
	void issuedBook(){
		cout<<"A book is issued"<<endl;
		totalBooks--;
	}
	
	void returnBook(){
		cout<<"A book is returned"<<endl;
		totalBooks++;
	}

	void static displayCount(){
		cout<<"Total available books: "<<totalBooks<<endl;
	}
};
int Library::totalBooks=5;
int main(){
	Library l1, l2, l3;
	l1.issuedBook();
	Library::displayCount();
	
	l2.issuedBook();
	Library::displayCount();
	l2.returnBook();
	Library::displayCount();

	l3.issuedBook();
	Library::displayCount();
	l3.returnBook();
	Library::displayCount();
}