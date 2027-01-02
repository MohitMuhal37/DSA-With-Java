public class ArrayTraversal {
    public static void main(String[] args) {
        int arr[] = {10,3,4,65,78,90};
        for(int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
        System.out.println();
        // Reverse
        for(int i = arr.length-1; i >= 0; i--) {
            System.out.println(arr[i]);
        }
    }
}