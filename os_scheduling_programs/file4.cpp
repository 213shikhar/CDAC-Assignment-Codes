// PRIORITY
#include <iostream>
#include <vector>
#include <algorithm>
using namespace std;
struct Process {
    int pid, arrival, burst, priority;
    int waiting, tat, completion;
};
int main() {
    vector<Process> p = {
        {1, 0, 4, 2},
        {2, 1, 3, 1},
        {3, 2, 6, 3},
        {4, 3, 2, 4}
    };
    int n = p.size();
    vector<bool> done(n, false);
    int completed = 0, time = 0;
    while (completed < n) {
        int idx = -1;
        int bestPriority = 9999;
        // Select highest priority (lowest number) among arrived processes
        for (int i = 0; i < n; i++) {
            if (!done[i] && p[i].arrival <= time) {
                if (p[i].priority < bestPriority) {
                    bestPriority = p[i].priority;
                    idx = i;
                }
            }
        }
        // If nothing has arrived yet, move time
        if (idx == -1) {
            time++;
            continue;
        }
        time += p[idx].burst;         // Run selected process
        p[idx].completion = time;     // Finish time
        p[idx].tat = p[idx].completion - p[idx].arrival;
        p[idx].waiting = p[idx].tat - p[idx].burst;
        done[idx] = true;
        completed++;
    }
    float avgWT = 0, avgTAT = 0;
    cout << "Process\tAT\tBT\tPri\tWT\tTAT\n";
    for (auto &x : p) {
        cout << "P" << x.pid << "\t" << x.arrival << "\t" << x.burst
             << "\t" << x.priority << "\t" << x.waiting 
             << "\t" << x.tat << "\n";
        avgWT += x.waiting;
        avgTAT += x.tat;
    }
    cout << "\nAverage Waiting Time: " << avgWT / n;
    cout << "\nAverage Turnaround Time: " << avgTAT / n << "\n";
    return 0;
}
/*PS C:\Users\shikh\Desktop\CDAC\OS\scheduling_programs> ./file4.exe
Process AT      BT      Pri     WT      TAT
P1      0       4       2       0       4
P2      1       3       1       3       6
P3      2       6       3       5       11
P4      3       2       4       10      12
Average Waiting Time: 4.5
Average Turnaround Time: 8.25*/