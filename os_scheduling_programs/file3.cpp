// ROUND ROBIN
#include <iostream>
#include <queue>
#include <vector>
using namespace std;
struct Process {
    int pid, arrival, burst, remaining, completion, waiting, tat;
};
int main() {
    int n = 4;
    int tq = 3;
    Process p[n] = {
        {1, 0, 5, 5},
        {2, 1, 3, 3},
        {3, 2, 8, 8},
        {4, 3, 6, 6}
    };
    queue<int> q;
    vector<int> gantt_process;
    vector<int> gantt_time;
    int time = 0, completed = 0;
    vector<bool> inQueue(n, false);
    // Add first arrivals
    while (time <= 100) {
        for (int i = 0; i < n; i++) {
            if (p[i].arrival == time && !inQueue[i]) {
                q.push(i);
                inQueue[i] = true;
            }
        }
        if (!q.empty()) {
            int i = q.front();
            q.pop();
            gantt_process.push_back(p[i].pid);
            int exec = min(tq, p[i].remaining);
            time += exec;
            p[i].remaining -= exec;
            gantt_time.push_back(time);
            // Add any processes arriving during this execution
            for (int t = time - exec + 1; t <= time; t++) {
                for (int j = 0; j < n; j++) {
                    if (p[j].arrival == t && !inQueue[j]) {
                        q.push(j);
                        inQueue[j] = true;
                    }
                }
            }
            if (p[i].remaining > 0) {
                q.push(i);
            } else {
                p[i].completion = time;
                completed++;
                if (completed == n) break;
            }
        } else {
            time++;
        }
    }
    float avgWT = 0, avgTAT = 0;
    for (int i = 0; i < n; i++) {
        p[i].tat = p[i].completion - p[i].arrival;
        p[i].waiting = p[i].tat - p[i].burst;
        avgWT += p[i].waiting;
        avgTAT += p[i].tat;
    }
    cout << "Process\tArrival\tBurst\tWaiting\tTurnaround\n";
    for (int i = 0; i < n; i++) {
        cout << "P" << p[i].pid << "\t"
             << p[i].arrival << "\t"
             << p[i].burst << "\t"
             << p[i].waiting << "\t"
             << p[i].tat << "\n";
    }
    cout << "\nAverage Waiting Time: " << avgWT / n;
    cout << "\nAverage Turnaround Time: " << avgTAT / n << "\n";
    cout << "\nGantt Chart:\n";
    cout << "0";
    for (int i = 0; i < gantt_process.size(); i++) {
        cout << " --P" << gantt_process[i] << "-- " << gantt_time[i];
    }
    return 0;
}
/*PS C:\Users\shikh\Desktop\CDAC\OS\scheduling_programs> ./file3.exe
Process Arrival Burst   Waiting Turnaround
P1      0       5       9       14
P2      1       3       2       5
P3      2       8       12      20
P4      3       6       11      17
Average Waiting Time: 8.5
Average Turnaround Time: 14
Gantt Chart:
0 --P1-- 3 --P2-- 6 --P3-- 9 --P4-- 12 --P1-- 14 --P3-- 17 --P4-- 20 --P3-- 22*/