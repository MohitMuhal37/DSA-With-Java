public class headTailRecursion {

    public static void head(int n) {
        if(n > 0) {
            head(n-1);
            System.out.println(n);
        }
    }
    public static void tail(int n) {
        if(n > 0) {
            System.out.print("Enter Value of a = ");
            head(n-1);
        }
    }
    public static void main(String[] args) {
        head(5);
    }
}
