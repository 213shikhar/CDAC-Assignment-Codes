// FCFS
#include <bits/stdc++.h>
using namespace std;
struct Process {
    string id;
    int arrival;
    int burst;
    int start = 0;
    int completion = 0;
    int waiting = 0;
    int turnaround = 0;
};
int main() {
    // Input processes (given problem)
    vector<Process> procs = {
        {"P1", 0, 4},
        {"P2", 1, 3},
        {"P3", 2, 6},
        {"P4", 3, 2}
    };
    // Sort by arrival time (FCFS)
    sort(procs.begin(), procs.end(), [](const Process &a, const Process &b){
        if (a.arrival == b.arrival) return a.id < b.id;
        return a.arrival < b.arrival;
    });
    int time = 0;
    double total_wait = 0;
    double total_turn = 0;
    // Simulate FCFS
    for (auto &p : procs) {
        // CPU idle until process arrives
        if (time < p.arrival) time = p.arrival;
        p.start = time;
        p.completion = p.start + p.burst;
        p.turnaround = p.completion - p.arrival;
        p.waiting = p.start - p.arrival;
        time = p.completion;
        total_wait += p.waiting;
        total_turn += p.turnaround;
    }
    // Output table
    cout << left << setw(8) << "Process"
         << setw(10) << "Arrival"
         << setw(8) << "Burst"
         << setw(8) << "Start"
         << setw(12) << "Completion"
         << setw(12) << "Turnaround"
         << setw(10) << "Waiting" << "\n";
    for (auto &p : procs) {
        cout << left << setw(8) << p.id
             << setw(10) << p.arrival
             << setw(8) << p.burst
             << setw(8) << p.start
             << setw(12) << p.completion
             << setw(12) << p.turnaround
             << setw(10) << p.waiting << "\n";
    }
    cout << fixed << setprecision(2);
    cout << "\nAverage waiting time    = " << total_wait / procs.size() << " units\n";
    cout << "Average turnaround time = " << total_turn / procs.size() << " units\n";
    return 0;
}
/*PS C:\Users\shikh\Desktop\CDAC\OS\scheduling_programs> ./file1.exe
Process Arrival   Burst   Start   Completion  Turnaround  Waiting   
P1      0         4       0       4           4           0
P2      1         3       4       7           6           3
P3      2         6       7       13          11          5
P4      3         2       13      15          12          10        

Average waiting time    = 4.50 units
Average turnaround time = 8.25 units*/