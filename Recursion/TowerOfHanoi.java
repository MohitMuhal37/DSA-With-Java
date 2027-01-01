public class TowerOfHanoi {
    
    public static void toh(int n, int a, int b, int c) {
        if(n > 0) {
            toh(n-1,a,c,b);
            System.out.println("Move disk from "+a+" to "+c);
            toh(n-1,b,a,c);
        }
    }

    public static void main(String[] args) {
        toh(3, 10, 20, 30);
    }
}
