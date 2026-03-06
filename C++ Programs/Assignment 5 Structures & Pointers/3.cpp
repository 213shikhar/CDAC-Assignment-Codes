#include <iostream>
using namespace std;
struct Employee {
    int id;
    char name[50];
    float salary;
};
int main() {
    Employee e[5];
    for(int i=0;i<5;i++) {
        cout << "Enter id, name, salary: ";
        cin >> e[i].id >> e[i].name >> e[i].salary;
    }
    cout << "Employees with salary > 50000:";
    for(int i=0;i<5;i++)
        if(e[i].salary > 50000)
            cout << e[i].id << " " << e[i].name << " " << e[i].salary << endl;
    return 0;
}