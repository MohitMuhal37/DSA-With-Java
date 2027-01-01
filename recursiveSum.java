public class recursiveSum {

    public static int recursivesum(int n) {
        if(n == 0 || n < 0) 
        return 0;
    return n+recursivesum(n-1);
        
}
    public static void main(String[] args) {
        System.out.println(recursivesum(8));
    }
}
