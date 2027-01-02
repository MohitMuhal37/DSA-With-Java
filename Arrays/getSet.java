public class getSet {

    public static int get(int arr[], int index) {
        return arr[index];
    }

    public static void set(int arr[], int index, int value) {
         arr[index] = value;
    }

    public static void main(String[] args) {
        int arr[] = {10,20,30,40,50,60,70};
        System.out.println(get(arr, 5));
        set(arr, 3, 75);
        for(int x : arr) {
            System.out.format("%3d",x);
        }
    }
}
