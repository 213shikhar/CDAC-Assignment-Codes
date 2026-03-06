// #include<iostream>
// using namespace std;
//
// int fibonacci(int n) {
//     if (n <= 1) return n;
//     int a = 0, b = 1, c;
//     for (int i = 2; i <= n; i++) {
//         c = a + b;
//         a = b;
//         b = c;
//     }
//     return b;
// }
//
// int main() {
//     int n;
//     char cont;
//     while (true) {
//         cout << "Enter n: ";
//         cin >> n;
//         cout << n << "th Fibonacci = " << fibonacci(n) << endl;
//         cout << "Another? (y/n): ";
//         cin >> cont;
//         if (cont == 'n') break;
//     }
//     return 0;
// }
#include <iostream>

int main() {
    long cpp_version = __cplusplus;
    std::cout << "C++ version: " << cpp_version << std::endl;

    if (cpp_version == 199711L) {
        std::cout << "C++98/03" << std::endl;
    } else if (cpp_version == 201103L) {
        std::cout << "C++11" << std::endl;
    } else if (cpp_version == 201402L) {
        std::cout << "C++14" << std::endl;
    } else if (cpp_version == 201703L) {
        std::cout << "C++17" << std::endl;
    } else if (cpp_version == 202002L) {
        std::cout << "C++20" << std::endl;
    } else if (cpp_version > 202002L) {
        std::cout << "C++23 or later" << std::endl;
    } else {
        std::cout << "Unknown or older C++ standard" << std::endl;
    }

    return 0;
}