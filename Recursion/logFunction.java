import java.util.Scanner;

public class logFunction {

    public static int logRec(int a, int b) {
        if(a < b) {
            return 0;
        }
        return 1+logRec(a/b, b);
    }
    
    // Time complexity O(logn)
    public static int logLoop(int a, int b) {
        int count = 0;
        while(a > 1) {
            a = a/b;
            count++;
        }
        return count;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter First Value = ");
        int a = sc.nextInt();
        System.out.print("Enter Second Value = ");
        int b = sc.nextInt();
        System.out.println(logLoop(a, b));
        System.out.println(logRec(a, b));
        sc.close();
    }
}
