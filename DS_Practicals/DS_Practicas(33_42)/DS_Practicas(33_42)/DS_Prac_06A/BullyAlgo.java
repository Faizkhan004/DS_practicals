import java.util.*;

public class BullyAlgo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        int p[] = new int[n];

        // process IDs
        System.out.println("Enter process IDs:");
        for (int i = 0; i < n; i++) {
            p[i] = sc.nextInt();
        }

        // crashed process
        System.out.print("Enter crashed process ID: ");
        int crash = sc.nextInt();

        int max = -1;

        // election: highest alive process wins
        for (int i = 0; i < n; i++) {
            if (p[i] != crash && p[i] > max) {
                max = p[i];
            }
        }

        System.out.println("New Coordinator is: " + max);
    }
}