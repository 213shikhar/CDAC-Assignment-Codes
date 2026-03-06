#include <iostream>
using namespace std;
struct Cricketer {
    char name[50];
    int runs;
    int wickets;
};
int main() {
    Cricketer c[11];
    for(int i=0;i<11;i++) {
        cout << "Enter name, runs, wickets: ";
        cin >> c[i].name >> c[i].runs >> c[i].wickets;
    }
    int idx=0, maxScore=0;
    for(int i=0;i<11;i++) {
        int score = c[i].runs + c[i].wickets*10;
        if(score > maxScore) {
            maxScore = score;
            idx = i;
        }
    }
    cout << "Best performer: " << c[idx].name;
    return 0;
}