public class Sudoku {
    public static boolean isSafe(int mat[][], int row, int col, int dig){
        for(int j = 0; j< mat[0].length; j++){
            if(mat[row][j] == dig){
                return false;
            }
        }

        for(int i = 0; i< mat.length; i++){
            if(mat[i][col] == dig){
                return false;
            }
        }

        int sr = (row/2)*2, sc = (col/3)*3;
        for(int i = sr; i<sr+2; i++){
            for(int j = sc; j<sc+3; j++){
                if(mat[i][j] == dig){
                    return false;
                }
            }
        }
        

        return true;
    }

    public static void completeSudoku(int mat[][], int row, int col){
        if(row == mat.length){
            printSudoku(mat);
            return;
        }

        int nextRow = row, nextCol = col + 1;
        if(col+1 == mat[0].length){
            nextRow = row+1;
            nextCol = 0;
        }

        if(mat[row][col] != 0){
            completeSudoku(mat, nextRow, nextCol);
            return;
        }

        for(int dig=1;dig<=mat.length;dig++){
            if(isSafe(mat, row, col, dig)){
                mat[row][col] = dig;
                completeSudoku(mat, nextRow, nextCol);
                mat[row][col] = 0;   //backtracking
            }
        }
    }

    public static void printSudoku(int mat[][]){
        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat[0].length;j++){
                System.out.print(mat[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String args[]){
        int mat[][] = {
            {0,0,0,0,0,6},
            {0,0,0,1,2,3},
            {2,0,0,0,0,0},
            {0,6,4,0,3,0},
            {0,1,2,6,4,0},
            {6,4,5,0,0,0},
        };

        completeSudoku(mat, 0,0);
    }
}