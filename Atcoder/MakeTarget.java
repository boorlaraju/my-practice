import java.io.*;
import java.util.*;

public class MakeTarget {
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
        int n=in.nextInt();
        char[][] grid = new char[n][n];
        for(int i=0;i<n;i++)
        {
            int j=n+1-i;
            if(i<=j)
            {
                if(i%2!=0)
                {
                    if(j<=n )
                    {
                        grid[i][i]='#';
                    }
                    if(j<n)
                    {
                        grid[j][j]='#';
                    }
                }else
                {
                    if(i<=n)
                    {

                        grid[i][i]='.';
                        
                    }
                    if(j<=n)
                    {
                        grid[j][j]='.';
                    }
                }
            }
        }
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                System.out.print(grid[i][j]);
            }
            System.out.println();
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