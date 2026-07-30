# CPU Scheduling Simulator

A Java command-line simulator that models how an operating system schedules
processes on a CPU under three classic scheduling algorithms. Given a workload
of tasks, it runs the chosen algorithm and reports the execution order and
per-process timing.

## Algorithms

- **FCFS** — First-Come, First-Served (`FCFS.java`)
- **Priority** — priority-based scheduling (`Priority.java`)
- **RR** — Round Robin with time-quantum preemption (`RR.java`)

## Design

- `Task.java` — a process/task and its attributes (arrival, burst, priority)
- `CPU.java` — the CPU model that executes tasks
- `Algorithm.java` — the common scheduling interface each algorithm implements
- `Driver.java` — parses the workload file and drives the simulation

## Build & run

```bash
javac *.java
java Driver <FCFS|Priority|RR> schedule.txt
```

`schedule.txt` lists the tasks to schedule; the program prints each dispatch and
completion as the simulation runs.

## Topics

Operating systems, CPU scheduling, process management, Java.
