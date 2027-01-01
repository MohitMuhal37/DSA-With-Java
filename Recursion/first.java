public class first {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        int c = sum(a, b);
        System.out.println(c);
        // System.out.println();
        // fun(a);
        // System.out.println();
        // funn(c);
    }
    // Calling Phase
    public static void fun(int n) {
        if(n > 0) {
            System.out.println(n);
            fun(n-1);
        }
    }
    // returning Phase
    public static void funn(int n) {
        if(n > 0) {
            funn(n-1);
            System.out.println(n);
        }
    }
    public static int sum(int x, int y) {
        int z = x + y;
        return z;
    }
}
