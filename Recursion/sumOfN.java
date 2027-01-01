public class sumOfN {
    
    // O(1) time complexity
    public static int sum(int n) {
        return n*(n+1)/2;
    }
    public static void main(String[] args) {
        System.out.println(sum(5));
    }
}