public class fibonnachi {
    
    public static int f[];
    public static int fib(int n) {
        if(n <= 1) {
            return n;
        }
        if(f[n-2] == -1){
            f[n-2] = fib(n-2);
        }
        if(f[n-1] == -1){
            f[n-1] = fib(n-1);
        }
        return f[n-2]+f[n-1];
    }

    public static void main(String[] args) {
        f = new int[]{-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,};
        System.out.println(fib(3));
    }
}
