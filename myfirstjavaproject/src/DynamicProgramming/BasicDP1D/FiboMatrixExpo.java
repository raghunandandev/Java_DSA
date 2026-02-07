package DynamicProgramming.BasicDP1D;

public class FiboMatrixExpo {
    public static int[][] multiply(int a[][],int b[][]){
        int m = a.length;
        int n = b[0].length;
        int c[][] = new int[m][n];

        for(int i=0;i<2;i++){
            for(int j=0;j<2;j++){
                for(int k=0;k<2;k++){
                    c[i][j] += a[i][k] * b[k][j];
                    //System.out.println(c[i][j]);
                }
            }
        }
        return c;
    }
    public static int[][] matrixExpo(int[][] base,int exp,int [][]result){
        if(exp == 0){
            return new int[][]{{1,0},{0,1}};
        }

        int half[][] = matrixExpo(base,exp / 2,result);
        result = multiply(half,half);
        if((exp % 2) == 1) {
            result = multiply(result,base);
        }
        return result;
    }
    public static int fib(int n) {
        if(n == 0) return 0;
        int result[][] = {{1,0},{0,1}};
        int base[][] = {{1,1},{1,0}};

        result = matrixExpo(base,n-1,result);
        //System.out.println(result[0][1]+","+result[1][0]);
         
        return result[0][0];
    }
    public static void main(String[] args) {
        System.out.println(fib(6));
    }
}
