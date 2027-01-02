public class arrayInsertion {

    public static void insert(int arr[], int size, int index, int value) {
        for(int i = size-1; i >= index; i--) {
            arr[i+1] = arr[i];
        }
        arr[index] = value;
    }
    public static void main(String[] args) {
        int arr [] = new int[10];
        arr[0] = 203; arr[1] = 34;
        insert(arr, 4, 1, 50);
        for(int x : arr) {
            System.out.println(x);
        }
    }
}
