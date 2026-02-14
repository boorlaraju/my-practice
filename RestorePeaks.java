import java.util.*;

public class RestorePeaks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] r = new int[2 * n + 1];
        
        // Reading input
        for (int i = 0; i < 2 * n + 1; i++) {
            r[i] = sc.nextInt();
        }
        
        int peaksReduced = 0;
        
        // Iterate through even indices (mountain peaks)
        for (int i = 1; i < 2 * n && peaksReduced < k; i += 2) {
            if (r[i] > r[i - 1] + 1 && r[i] > r[i + 1] + 1) {
                // Decrease peak by 1
                r[i]--;
                peaksReduced++;
            }
        }
        
        
        for (int i = 0; i < 2 * n + 1; i++) {
            System.out.print(r[i] + " ");
        }
    }
}
