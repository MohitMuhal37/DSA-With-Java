public class recursiveGCD {
    
    public static int gcd(int a,int b) {
        if(a > b) {
            return gcd(a-b, b);
        }if(a < b){
            return gcd(a,b - a);
        }
        return a;
    }
    public static void main(String[] args) {
        System.out.println(gcd(20, 32));
    }
}
