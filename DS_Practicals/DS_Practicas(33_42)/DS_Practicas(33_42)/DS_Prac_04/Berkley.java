import java.util.*;

public class Berkley {

    // convert time to seconds
    static int toSec(int h, int m, int s) {
        return h * 3600 + m * 60 + s;
    }

    // convert seconds back to h:m:s
    static void printTime(int sec) {
        sec = (sec + 86400) % 86400; // handle negative
        int h = sec / 3600;
        int m = (sec % 3600) / 60;
        int s = sec % 60;
        System.out.println(h + ":" + m + ":" + s);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();

        // server time
        System.out.println("Enter Server Time (h m s): ");
        int h = sc.nextInt();
        int m = sc.nextInt();
        int s = sc.nextInt();

        int server = toSec(h, m, s);

        int diff[] = new int[n];

        // node input
        for (int i = 0; i < n; i++) {
            System.out.println("Enter Node " + (i + 1) + " time:");
            int nh = sc.nextInt();
            int nm = sc.nextInt();
            int ns = sc.nextInt();

            int node = toSec(nh, nm, ns);
            diff[i] = node - server;

            System.out.println("Diff = " + diff[i]);
        }

        // average (include server = 0)
        int sum = 0;
        for (int i = 0; i < n; i++) sum += diff[i];

        int avg = sum / (n + 1);

        System.out.println("\nAverage offset = " + avg);

        // new server time
        System.out.print("\nNew Server Time: ");
        printTime(server + avg);

        // new node times
        for (int i = 0; i < n; i++) {
            System.out.print("Node " + (i + 1) + ": ");
            printTime(server + avg);
        }
    }
}