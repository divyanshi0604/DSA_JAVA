public class N_Queens{
    static int count=0;
    public static boolean is_safe(char board[][], int row, int col){
        //vertical
        for(int i=row-1; i>=0; i-- ){
            if(board[i][col]=='Q'){
                return false;
            }
        }

        //left diagonal
        for(int i=row-1, j=col-1; i>=0 && j>=0; i--, j-- ){
            if(board[i][j]=='Q'){
                return false;
            }
        }

        //right diagonal
        for(int i=row-1, j=col+1; i>=0 && j<board.length; i--, j++ ){
            if(board[i][j]=='Q'){
                return false;
            }
        }
        return true;
    }
    public static boolean Queens(char board[][], int row){
        if(row==board.length){   //base case
            // printboard(board);
            count++;
            return true;
        }

        for(int j=0; j<board.length; j++){
            if(is_safe(board,row,j)){
                board[row][j]='Q';
                if(Queens(board, row+1)){  //recursion function call
                return true;  //here trying third solution of printing onlyone possible ways
            }}
            board[row][j]='.';  //backtracking function after return
    }
    return false;
}

    public static void printboard(char board[][]){
        System.out.println("-----------chess board----------");
        for(int i=0; i<board.length;i++){
            for(int j=0; j<board.length; j++){
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        int n=4;
        char board[][]=new char[n][n];
        //initializing the board to . by default when no queen is there
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                board[i][j]='.';
            }
        }

        if(Queens(board, 0)){
            System.out.println("solution is possible");
            printboard(board);
        }
        else{
            System.out.println("solution is not possible");
        }
        // System.out.println("total number of ways to solve N queens problem "+count);
    }
}