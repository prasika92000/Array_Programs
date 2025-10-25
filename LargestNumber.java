public class LargestNumber {
     public static void main(String[] args) {
        int[] arr = {12, 45, 67, 23, 89, 34};
        int max = arr[0]; // assume first element is the largest

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i]; // update max if current element is larger
            }
        }

        System.out.println("The largest element is: " + max);
    }
}
