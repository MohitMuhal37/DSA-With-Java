public class deleteArray {
    
    public static void delete(int arr[],int index, int size) {
        int z = arr[index];
        for(int i = index; i < size-1; i++) {
            arr[i] = arr[i+1];
        }
        size--;
        System.out.println(z);
        System.out.println();
    }
    public static void main(String[] args) {
        int arr[] = new int[5];
        arr[0] = 10;
        arr[1] = 20;
        arr[3] = 30;
        arr[3] = 40;
        // arr[4] = 50;
        delete(arr, 2, 5);
        for(int x : arr) {
            System.out.println(x);
        }
    }
}
