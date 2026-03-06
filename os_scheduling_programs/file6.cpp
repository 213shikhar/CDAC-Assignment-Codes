// multilevel feedback queue
#include <iostream>
#include <vector>
#include <queue>
#include <algorithm>
using namespace std;
struct Process {
    int pid, arrival, burst, remaining;
    int completion, tat, waiting;
};
int main() {
    vector<Process> p = {
        {1, 0, 6, 6},
        {2, 1, 8, 8},
        {3, 2, 3, 3},
        {4, 3, 7, 7},
        {5, 4, 2, 2}
    };
    int n = p.size();
    queue<int> Q1;  // RR queue
    queue<int> Q2;  // FCFS queue
    vector<bool> added(n, false);
    int time = 0, completed = 0;
    int tq = 2;
    while (completed < n) {
        // Add arriving processes
        for (int i = 0; i < n; i++) {
            if (!added[i] && p[i].arrival <= time) {
                Q1.push(i); 
                added[i] = true;
            }
        }
        // If Q1 has processes (higher priority)
        if (!Q1.empty()) {
            int i = Q1.front(); 
            Q1.pop();
            int exec = min(tq, p[i].remaining);
            p[i].remaining -= exec;
            time += exec;
            // Insert new arrivals during execution
            for (int j = 0; j < n; j++) {
                if (!added[j] && p[j].arrival <= time) {
                    Q1.push(j);
                    added[j] = true;
                }
            }
            if (p[i].remaining > 0)
                Q1.push(i); // Not finished → stays in Q1
            else {
                p[i].completion = time;
                completed++;
            }
        }
        // If Q1 empty → run Q2 FCFS
        else if (!Q2.empty()) {
            int i = Q2.front();
            Q2.pop();
            time += p[i].remaining;
            p[i].remaining = 0;
            p[i].completion = time;
            completed++;
        }
        else {
            time++;
        }
    }
    cout << "PID\tAT\tBT\tCT\tTAT\tWT\n";
    float avgWT = 0, avgTAT = 0;
    for (auto &x : p) {
        x.tat = x.completion - x.arrival;
        x.waiting = x.tat - x.burst;
        cout << "P" << x.pid << "\t" << x.arrival << "\t"
             << x.burst << "\t" << x.completion << "\t"
             << x.tat << "\t" << x.waiting << "\n";
        avgWT += x.waiting;
        avgTAT += x.tat;
    }
    cout << "\nAverage Waiting Time: " << avgWT / n;
    cout << "\nAverage Turnaround Time: " << avgTAT / n << "\n";
    return 0;
}
/*PS C:\Users\shikh\Desktop\CDAC\OS\scheduling_programs> ./file6.exe
PID     AT      BT      CT      TAT     WT
P1      0       6       17      17      11
P2      1       8       25      24      16
P3      2       3       15      13      10
P4      3       7       26      23      16
P5      4       2       12      8       6
Average Waiting Time: 11.8
Average Turnaround Time: 17*/