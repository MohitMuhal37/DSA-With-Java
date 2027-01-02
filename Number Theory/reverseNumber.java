public class reverseNumber {
    
    public static void reverse(int n) {
        int result = 0;
        while(n > 0) {
            result = n % 10;
            System.out.println(result);
            n = n / 10;
        }
    }
    public static void main(String[] args) {
        reverse(22343);
    }
}
