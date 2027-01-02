public class sumOfArray {
    
    public static int sum(int arr[]){
        int sum = 0; 
        for(int x : arr) {
            sum += x;
        }
        return sum;
    }
    
    public static void main(String[] args) {
        int a[] = {12,43,65,78,87};
        System.out.println(sum(a));
    }
}
