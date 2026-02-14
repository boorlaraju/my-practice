import java.io.*;
import java.util.*;

public class SieveErastonese {
    static PrintWriter out;
    static FastReader in;

    public static void main(String[] args) throws Exception {
        in = new FastReader();
        out = new PrintWriter(System.out);

        int t = 1;
        while (t-- > 0) {
            solve();
        }

        out.flush();
        out.close();
    }

    static void solve() {
        // Your logic here
        int n=100;
        int prime[]= new int[101];
        for(int i=2;i<=n;i++)
        {
            prime[i]=1;
        }
        for(int i=2;i*i<=n;i++)
        {
            if(prime[i]==1)
            {
                for(int j=i*i ;j<=n;j+=i)
                {
                    prime[j]=0;
                }
            }
        }

        for(int i=2;i<=n;i++)
        {
            if(prime[i]==1)
            {
                System.out.println(i);
            }
        }
    }

    static class FastReader {
        BufferedReader br;
        StringTokenizer st;

        public FastReader() {
            br = new BufferedReader(new InputStreamReader(System.in));
        }

        String next() {
            while (st == null || !st.hasMoreElements()) {
                try {
                    st = new StringTokenizer(br.readLine());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return st.nextToken();
        }

        int nextInt() {
            return Integer.parseInt(next());
        }

        long nextLong() {
            return Long.parseLong(next());
        }

        double nextDouble() {
            return Double.parseDouble(next());
        }

        String nextLine() {
            String str = "";
            try {
                str = br.readLine();
            } catch (IOException e) {
                e.printStackTrace();
            }
            return str;
        }
    }
}