public class reverseArray {

    // reverse using auxilary arrray 
    public static void reverse(int a[], int b[], int size) {
        for(int i = size-1, j = 0; i > 0; i-- ,j++) {
            b[j] = a[i];
            System.out.println(b[j]);
        }
    }

    // inplace reversal
    public static void reverse(int a[], int size) {
        for(int i = 0, j = size-1; i < j; i++, j--) {
            int temp;
            temp = a[i];
            a[i] = a[j];
            a[j] = temp;
        }
        for(int x : a) {
            System.out.println(x);
        }
    }
    public static void main(String[] args) {
        int a[] = {10,20,30,40,50};
        int b[] = new int[6];
        reverse(a, b, 5);
        reverse(a, 5);
    }
}
