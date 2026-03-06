// SRTF
#include <iostream>
#include <vector>
#include <algorithm>
using namespace std;
struct Process {
    int pid, at, bt;
    int rt;     // remaining time
    int wt, tat;
};
int main() {
    vector<Process> p = {
        {1, 0, 8, 8},
        {2, 1, 4, 4},
        {3, 2, 9, 9},
        {4, 3, 5, 5}
    };
    int n = p.size();
    int completed = 0, time = 0;
    int minRemaining, shortest = -1;
    bool found;
    while (completed != n) {
        minRemaining = 1e9;
        found = false;
        // select process with shortest remaining time at current time
        for (int i = 0; i < n; i++) {
            if (p[i].at <= time && p[i].rt > 0 && p[i].rt < minRemaining) {
                minRemaining = p[i].rt;
                shortest = i;
                found = true;
            }
        }
        if (!found) {
            time++;
            continue;
        }
        // execute 1 unit of selected process
        p[shortest].rt--;
        // if process finished
        if (p[shortest].rt == 0) {
            completed++;
            int finish_time = time + 1;
            p[shortest].tat = finish_time - p[shortest].at;
            p[shortest].wt = p[shortest].tat - p[shortest].bt;
        }
        time++;
    }
    double avgWT = 0, avgTAT = 0;
    cout << "\nPID\tAT\tBT\tWT\tTAT\n";
    for (auto &x : p) {
        cout << "P" << x.pid << "\t" << x.at << "\t" << x.bt
             << "\t" << x.wt << "\t" << x.tat << "\n";
        avgWT += x.wt;
        avgTAT += x.tat;
    }
    cout << "\nAverage Waiting Time = " << avgWT / n;
    cout << "\nAverage Turnaround Time = " << avgTAT / n << "\n";
    return 0;
}
/*PS C:\Users\shikh\Desktop\CDAC\OS\scheduling_programs> ./file7.exe
PID     AT      BT      WT      TAT
P1      0       8       9       17
P2      1       4       0       4
P3      2       9       15      24
P4      3       5       2       7
Average Waiting Time = 6.5
Average Turnaround Time = 13*/