import java.util.Scanner;

public class fastPowFunction {
    
    public static int powRec(int a, int b) {
        if(b == 0) {
            return 1;
        }
        int result = powRec(a, b/a);
        return b % 2 == 0 ? result * result : result * result * a;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter First Value = ");
        int a = sc.nextInt();
        System.out.print("Enter Second Value = ");
        int b = sc.nextInt();
        System.out.println(powRec(a,b));
        sc.close();
    }
}
