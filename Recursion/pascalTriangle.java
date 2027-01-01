public class pascalTriangle {

    public static int pascal(int n, int r) {
        if(r == 0 || n == r) {
            return 1;
        }
        return pascal(n-1, r-1)+pascal(n-1, r);
    }
    public static void main(String[] args) {
        System.out.println(pascal(6, 3));
    }
}
