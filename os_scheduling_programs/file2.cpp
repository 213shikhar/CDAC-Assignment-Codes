//SJF
#include <bits/stdc++.h>
using namespace std;
struct Process {
    string id;
    int arrival;
    int burst;
    int start;
    int completion;
    int waiting;
    int turnaround;
};
int main() {
    vector<Process> p = {
        {"P1", 0, 8},
        {"P2", 1, 4},
        {"P3", 2, 9},
        {"P4", 3, 5}
    };
    int n = p.size();
    vector<bool> done(n, false);
    int time = 0;
    int completed = 0;
    while (completed < n) {
        // Find eligible processes (arrived + not done)
        int idx = -1;
        int minBurst = INT_MAX;
        for (int i = 0; i < n; i++) {
            if (!done[i] && p[i].arrival <= time) {
                if (p[i].burst < minBurst) {
                    minBurst = p[i].burst;
                    idx = i;
                }
            }
        }
        // If no process arrived yet, jump to next arriving process time
        if (idx == -1) {
            int nextArrival = INT_MAX;
            for (int i = 0; i < n; i++)
                if (!done[i])
                    nextArrival = min(nextArrival, p[i].arrival);
            time = nextArrival;
            continue;
        }
        // Execute process
        p[idx].start = time;
        p[idx].completion = time + p[idx].burst;
        p[idx].turnaround = p[idx].completion - p[idx].arrival;
        p[idx].waiting = p[idx].turnaround - p[idx].burst;
        time = p[idx].completion;
        done[idx] = true;
        completed++;
    }

    // Output results
    cout << left << setw(8) << "ID"
         << setw(10) << "Arrival"
         << setw(10) << "Burst"
         << setw(10) << "Start"
         << setw(12) << "Completion"
         << setw(12) << "Turnaround"
         << setw(10) << "Waiting" << "\n";
    double totalWT = 0, totalTAT = 0;
    for (auto &x : p) {
        cout << left << setw(8) << x.id
             << setw(10) << x.arrival
             << setw(10) << x.burst
             << setw(10) << x.start
             << setw(12) << x.completion
             << setw(12) << x.turnaround
             << setw(10) << x.waiting << "\n";
        totalWT += x.waiting;
        totalTAT += x.turnaround;
    }
    cout << fixed << setprecision(2);
    cout << "\nAverage Waiting Time = " << totalWT / n << "\n";
    cout << "Average Turnaround Time = " << totalTAT / n << "\n";
    return 0;
}
/*PS C:\Users\shikh\Desktop\CDAC\OS\scheduling_programs> ./file2.exe
ID      Arrival   Burst     Start     Completion  Turnaround  Waiting   
P1      0         8         0         8           8           0
P2      1         4         8         12          11          7
P3      2         9         17        26          24          15        
P4      3         5         12        17          14          9

Average Waiting Time = 7.75
Average Turnaround Time = 14.25*/