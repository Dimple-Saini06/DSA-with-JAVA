public class Gridways {
    public static int fact(int n){
        if(n==1 || n==2){
            return n;
        }

        return n * fact(n-1);
    }
    public static long findGrid(int n, int  m){
        int N = n-1, M = m-1;
        long upper = fact(N+M);
        long lower = fact(N) * fact(M);

        return upper / lower;
    }

    public static void main(String args[]){
        int n=4, m=4;
        System.out.print(findGrid(n,m));
    }
}