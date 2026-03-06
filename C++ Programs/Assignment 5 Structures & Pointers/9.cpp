#include <iostream>
using namespace std;
struct Movie {
    char title[50];
    char director[50];
    float rating;
};
int main() {
    int n;
    cout << "Enter number of movies: ";
    cin >> n;
    Movie m[n];
    for(int i=0;i<n;i++) {
        cout << "Enter title, director, rating: ";
        cin >> m[i].title >> m[i].director >> m[i].rating;
    }
    int idx=0;
    for(int i=1;i<n;i++)
        if(m[i].rating > m[idx].rating) idx=i;
    cout << "Highest rated movie: " << m[idx].title << " by " << m[idx].director;
    return 0;
}