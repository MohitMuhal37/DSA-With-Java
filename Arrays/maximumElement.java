public class maximumElement {
    
    public static int maxElement(int arr[]) {
        int max = -1;
        for(int x : arr) {
            if(x > max) {
                max = x;
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int a[] = {23,980,676,45098, 78865, 897};
        System.out.println(maxElement(a));
    }
}
