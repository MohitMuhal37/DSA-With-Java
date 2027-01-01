import java.util.Scanner;

public class factorialUsingRecursion {

    public static int factLoop(int n) {
        int fact = 1;
        int i = 0;
        for(i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("factorialUsingRecursion.main() = ");
        int n = sc.nextInt();
        System.out.print("Result is = "+factLoop(n));
        sc.close();
    }
}
