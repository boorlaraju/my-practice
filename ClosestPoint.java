import java.util.Scanner;

public class ClosestPoint {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt(); // Number of test cases

        while (t-- > 0) {
            int n = sc.nextInt(); // Number of points
            int[] arr = new int[n];

            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            int minDiff = Integer.MAX_VALUE;

            for (int i = 0; i < n - 1; i++) {
                int diff = arr[i + 1] - arr[i];
                minDiff = Math.min(minDiff, diff);
            }

            if (minDiff == 1) {
                System.out.println("NO");
            } else {
                System.out.println("YES");
            }
        }
    }
}
