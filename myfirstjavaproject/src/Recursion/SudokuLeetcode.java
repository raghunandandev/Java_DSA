package Recursion;

public class SudokuLeetcode {
    public static boolean isSafe(String board[][],int row,int col,char ch){
        //Check vertical
        for(int i=0;i<9;i++){
            if(board[i][col] == ch+""){
                return false;
            }
        }
        //check horizontal
        for(int j=0;j<9;j++){
            if(board[row][j] == ch+""){
                return false;
            }
        }

        //check in grid
        int sr = (row/3)*3;
        int sc = (col/3)*3;
        for(int i=sr;i<sr+3;i++){
            for(int j=sc;j<sc+3;j++){
                if(board[i][j] == ch+""){
                    return false;
                }
            }
        }

        return true;
    }
    public static boolean sudokuSolver(String board[][],int row,int col){
        if(row == 9){
            return true;
        }
        int nxtrow = row;
        int nxtcol = col+1;

        if(col+1 == 9){
            nxtrow = row+1;
            nxtcol = 0;
        }

        for(char ch = 49 ; ch <= 57 ; ch++){
            if(isSafe(board,row,col,ch)){
                if(sudokuSolver(board,nxtrow,nxtcol)){
                    return true;
                }
            }
        }
        return false;
    }
    public static boolean isValidSudoku(String[][] board) {
        return sudokuSolver(board,0,0);
    }

    public static void main(String args[]){
       String board[][] = {
        {"5","3",".",".","7",".",".",".","."},
        {"6",".",".","1","9","5",".",".","."},
        {".","9","8",".",".",".",".","6","."},
        {"8",".",".",".","6",".",".",".","3"},
        {"4",".",".","8",".","3",".",".","1"},
        {"7",".",".",".","2",".",".",".","6"},
        {".","6",".",".",".",".","2","8","."},
        {".",".",".","4","1","9",".",".","5"},
        {".",".",".",".","8",".",".","7","9"}
        };



        System.out.println(isValidSudoku(board));
    }
}
