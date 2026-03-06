// 27. A social media app wants to count the number of hashtags (#) and mentions (@) in a post.
#include <iostream>
#include <string>
using namespace std;

void countSymbols(string s, int &hash, int &at) {
    hash = at = 0;
    for (char c : s) {
        if (c == '#') hash++;
        else if (c == '@') at++;
    }
}

int main() {
    string post;
    cout << "Enter post: ";
    getline(cin, post);
    int h, a;
    countSymbols(post, h, a);
    cout << "Hashtags: " << h << ", Mentions: " << a;
    return 0;
}
