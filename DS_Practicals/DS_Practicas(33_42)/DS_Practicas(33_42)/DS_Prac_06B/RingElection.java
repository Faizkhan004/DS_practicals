import java.util.*;

public class RingElection {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();
        int p[] = new int[n];

        System.out.println("Enter process IDs:");
        for (int i = 0; i < n; i++) {
            p[i] = sc.nextInt();
        }

        System.out.print("Enter failed process ID: ");
        int fail = sc.nextInt();

        System.out.print("Enter starting process index (0 to " + (n - 1) + "): ");
        int start = sc.nextInt();

        int i = start;
        int max = -1;

        System.out.println("Election message passing:");

        // Ring traversal
        do {
            if (p[i] != fail) {
                System.out.println("Process " + p[i] + " passes message");
                if (p[i] > max) {
                    max = p[i];
                }
            }
            i = (i + 1) % n; // move in ring
        } while (i != start);

        System.out.println("New Coordinator is: " + max);
    }
}