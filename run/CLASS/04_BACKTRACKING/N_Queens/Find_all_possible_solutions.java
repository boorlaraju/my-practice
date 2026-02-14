
public class Find_all_possible_solutions {
    public static void print(char board[][])
    {
        System.out.println("-----------------------");
        for(int i=0;i<board.length;i++)
        {
            for(int j=0;j<board[0].length;j++)
            {
                System.out.print(board[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("-----------------------");
    }

    //this is to check all the posibilites.
    public static void place(char board[][],int row)
    {
        //base
        if(row == board.length)
        {
            print(board);
            return;
        }
        //loop for column 
        for(int j=0;j<board[0].length;j++)
        {
            board[row][j]='Q';
            place(board, row+1);
            board[row][j]='X';
        }
    }

    public static boolean isSafe(char board[][],int row,int col)
    {
        //vertically up
        for(int i=row-1;i>=0;i--)
        {
            if(board[i][col]=='Q') return false;
        }
        //diag left up
        for(int i=row-1,j=col-1;i>=0 && j>=0;i--,j--)
        {
            if(board[i][j]=='Q') return false;
        }
        //diag right up
        for(int i=row-1,j=col+1;i>=0 && j<board[0].length;i--,j++)
        {
            if(board[i][j]=='Q') return false;
        }
        return true;
    }

    //this is the main logic;
    public static void nQueens(char board[][],int row)
    {
        if(row==board.length)
        {
            print(board);
            return;
        }
        for(int j=0;j<board.length;j++)
        {
            if(isSafe(board,row,j))
            {
                board[row][j]='Q';
                nQueens(board, row+1);
                board[row][j]='x';
            }
        }
    }


    public static void main(String[] args) {
        
        int n=4;
        char board[][]=new char[n][n];

        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                board[i][j]='x';
            }
        }

       // place(board,0); //this is to check all possible ways 
       nQueens(board,0);


        
    }
}
