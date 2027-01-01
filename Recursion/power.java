import java.util.Scanner;

public class power {
    
    public static int powLoop(int a, int b) {
        int product = 1;
        int i = 1;
        for(i = 1; i <= b; i++) {
            product *= a;
        }
        return product;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Value of a = ");
        int a = sc.nextInt();
        System.out.print("Enter Value of b = ");
        int b = sc.nextInt();
        System.out.println("Result of pow fnx is = "+powLoop(a, b));
        sc.close();
    }
}