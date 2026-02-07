package Recursion;

public class NQueens {
    static int count=0;
    public static void printBoard(char board[][]){
        System.out.println("---------Chess Board-----------");
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board.length;j++){
                System.out.print(board[i][j]+" "); 
            }
            System.out.println();
        }
        
    }

    public static boolean isSafe(char board[][],int row ,int col){
        // vertical up
        for(int i=row,j=col;i>=0;i--){
            if(board[i][j]=='Q'){
                return false;
            }
        }

        // diagonal right up
        for(int i=row,j=col;i>=0 && j<board.length;i--,j++){
            if(board[i][j]=='Q'){
                return false;
            }
        }
        // diagonal left up
        for(int i=row,j=col;i>=0 && j>=0;i--,j--){
            if(board[i][j]=='Q'){
                return false;
            }
        }
        return true;
    }

    public static void nQueens(char board[][],int row){
        //base case
        if(row==board.length){
            count++;
            printBoard(board);
            return;
        }

        for(int j=0;j<board.length;j++){
            if(isSafe(board,row,j)){
                board[row][j]='Q';
                nQueens(board,row+1);
                board[row][j]='x'; //Backtracking step
            }
        }
    }

    public static void main(String args[]){
        
        int n=4;
        char board[][] = new char[n][n];
        for(int i = 0;i<n;i++){
            for(int j=0;j<n;j++){
                board[i][j]='x';
            }
        }

        nQueens(board, 0);
        // if(nQueens(board, 0)){
        //     System.out.print("Solution is possible :");
        //     printBoard(board);
        // }else{
        //     System.out.print("Solution is not possible : ");
        //     printBoard(board);
        // }
        System.out.print("Total Number of ways are : "+count);
    }
}
