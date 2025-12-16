import java.util.*;
class Process {
    int pid;
    int burstTime;
    int remainingTime;

    Process(int pid, int burstTime) {
        this.pid = pid;
        this.burstTime = burstTime;
        this.remainingTime = burstTime;
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();
        Queue<Process> queue = new LinkedList<>();
        for (int i = 1; i <= n; i++) {
            System.out.print("Enter burst time for Process " + i + ": ");
            int bt = sc.nextInt();
            queue.add(new Process(i, bt));
        }
        System.out.print("Enter Time Quantum: ");
        int tq = sc.nextInt();
        int time = 0;
        System.out.println("\n--- CPU Scheduling Start ---");
        while (!queue.isEmpty()) {
            Process p = queue.poll();
            if (p.remainingTime > tq) {
                time += tq;
                p.remainingTime -= tq;
                System.out.println("Process " + p.pid + 
                                   " executed for " + tq + 
                                   " units. Remaining = " + p.remainingTime);
                queue.add(p);
            } else {
                time += p.remainingTime;
                System.out.println("Process " + p.pid + 
                                   " executed for " + p.remainingTime + 
                                   " units. Completed.");
                p.remainingTime = 0;
            }
        }
        System.out.println("\nTotal CPU Time: " + time);
        sc.close();
    }
}
