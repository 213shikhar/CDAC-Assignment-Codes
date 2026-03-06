// Create two base classes Sports (with score) and Academics (with marks). Derive a class Result that inherits from both and displays final score.
#include <iostream>
using namespace std;

class Sports {
protected:
    int score;
public:
    void setScore(int s) {
        score = s;
    }
    int getScore() const {
        return score;
    }
};
class Academics {
protected:
    int marks;
public:
    void setMarks(int m) {
        marks = m;
    }
    int getMarks() const {
        return marks;
    }
};
class Result : public Sports, public Academics {
public:
    void displayResult() {
        int finalResult = marks + score;
        cout << "Academic Marks: " << marks << endl;
        cout << "Sports Score  : " << score << endl;
        cout << endl;
        cout << "Final Result  : " << finalResult << endl;
    }
};
int main() {
    Result r1;
    r1.setMarks(85);    // from Academics
    r1.setScore(40);    // from Sports
    r1.displayResult();
    return 0;
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice2> ./inh7.exe
Academic Marks: 85
Sports Score  : 40

Final Result  : 125*/