public class matrixZeroes {
    public static void setMat(int mat[][]){
        int n = mat.length;
        int m = mat[0].length;
        for(int i=1;i<n;i++){
            for(int j=1; j<m; j++){
                if(mat[i][j] == 0){
                    mat[0][j] = 0;
                    mat[i][0] = 0;
                }
            }
        }

        for(int i=n-1;i>=0;i--){
            for(int j=m-1;j>=0;j--){
                if(mat[0][j] == 0 || mat[i][0] == 0){
                    mat[i][j] = 0;
                }
            }
        }
        
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(mat[i][j]);
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        int mat[][] = {{1,1},{1,0}};
        setMat(mat);
    }
}