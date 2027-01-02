public class arrayAppend {

    public static void append(int arr[],int size) {
        int value = 90;
            if(size < arr.length){
                arr[size] = value;
                size++;
            }
            for(int x : arr) {
                System.out.println(x);
            }
        }
    public static void main(String[] args) {
        int a[] = new int[4];
        a[0] = 10; a[1] = 23;
        append(a, 2);
    }
}
