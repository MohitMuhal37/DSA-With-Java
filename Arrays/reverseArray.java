public class reverseArray {

    // reverse using auxilary arrray 
    public static void reverse(int a[], int b[], int size) {
        for(int i = size-1, j = 0; i > 0; i-- ,j++) {
            b[j] = a[i];
            System.out.println(b[j]);
        }
    }
    public static void main(String[] args) {
        int a[] = {10,20,30,40,50};
        int b[] = new int[6];
        reverse(a, b, 5);
    }
}
