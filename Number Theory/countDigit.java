public class countDigit {

    public static void count(int n) {
        int counter = 0;
        while(n > 0) {
            counter++;
            n = n / 10;
        }
        System.out.println(counter);
    }
    public static void main(String[] args) {
        count(12345);
    }
}
