// Multilevel
#include <iostream>
#include <vector>
#include <queue>
#include <algorithm>
using namespace std;
struct Process {
    int pid, arrival, burst, remaining, qid;
    int completion, tat, waiting;
};
int main() {
    vector<Process> p = {
        {1, 0, 6, 6, 1},
        {2, 2, 8, 8, 1},
        {3, 4, 7, 7, 2},
        {4, 6, 3, 3, 2},
        {5, 8, 5, 5, 1}
    };
    int n = p.size();
    queue<int> q1; // RR
    queue<int> q2; // FCFS
    int time = 0, completed = 0;
    vector<bool> inQueue(n, false);
    int tq = 3;
    while (completed < n) {
        // Insert available processes into their queue
        for (int i = 0; i < n; i++) {
            if (!inQueue[i] && p[i].arrival <= time) {
                if (p[i].qid == 1) q1.push(i);
                else q2.push(i);
                inQueue[i] = true;
            }
        }
        // If Queue 1 has processes → run RR
        if (!q1.empty()) {
            int i = q1.front();
            q1.pop();
            int exec = min(tq, p[i].remaining);
            time += exec;
            p[i].remaining -= exec;
            // Add newly arrived processes while executing
            for (int j = 0; j < n; j++) {
                if (!inQueue[j] && p[j].arrival <= time) {
                    if (p[j].qid == 1) q1.push(j);
                    else q2.push(j);
                    inQueue[j] = true;
                }
            }
            if (p[i].remaining > 0) q1.push(i);
            else {
                p[i].completion = time;
                completed++;
            }
        }
        // If Queue 1 is empty → run Queue 2 FCFS
        else if (!q2.empty()) {
            int i = q2.front();
            q2.pop();
            time += p[i].remaining;
            p[i].remaining = 0;
            p[i].completion = time;
            completed++;
        }
        else {
            time++;
        }
    }
    // Calculate metrics
    float avgWT1 = 0, avgTAT1 = 0, count1 = 0;
    float avgWT2 = 0, avgTAT2 = 0, count2 = 0;
    cout << "PID\tAT\tBT\tQ\tCT\tTAT\tWT\n";
    for (auto &x : p) {
        x.tat = x.completion - x.arrival;
        x.waiting = x.tat - x.burst;
        cout << "P" << x.pid << "\t" << x.arrival 
             << "\t" << x.burst << "\t" << x.qid
             << "\t" << x.completion << "\t"
             << x.tat << "\t" << x.waiting << "\n";
        if (x.qid == 1) {
            avgTAT1 += x.tat; 
            avgWT1 += x.waiting; 
            count1++;
        } else {
            avgTAT2 += x.tat; 
            avgWT2 += x.waiting; 
            count2++;
        }
    }
    cout << "\nQueue 1 (RR) Average Waiting Time: " << avgWT1 / count1;
    cout << "\nQueue 1 (RR) Average Turnaround Time: " << avgTAT1 / count1;
    cout << "\n\nQueue 2 (FCFS) Average Waiting Time: " << avgWT2 / count2;
    cout << "\nQueue 2 (FCFS) Average Turnaround Time: " << avgTAT2 / count2;
    cout << "\n\nOverall Average Waiting Time: " 
         << (avgWT1 + avgWT2) / n;
    cout << "\nOverall Average Turnaround Time: " 
         << (avgTAT1 + avgTAT2) / n << "\n";
    return 0;
}
/*PS C:\Users\shikh\Desktop\CDAC\OS\scheduling_programs> ./file5.exe 
PID     AT      BT      Q       CT      TAT     WT
P1      0       6       1       9       9       3
P2      2       8       1       17      15      7
P3      4       7       2       26      22      15
P4      6       3       2       29      23      20
P5      8       5       1       19      11      6
Queue 1 (RR) Average Waiting Time: 5.33333
Queue 1 (RR) Average Turnaround Time: 11.6667
Queue 2 (FCFS) Average Waiting Time: 17.5
Queue 2 (FCFS) Average Turnaround Time: 22.5
Overall Average Waiting Time: 10.2
Overall Average Turnaround Time: 16*/