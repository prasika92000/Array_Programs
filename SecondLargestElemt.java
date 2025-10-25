import java.util.Arrays;
import java.util.Collections;

class SecondLargestElemt{
    public static void main (String[] args){
    
    //int arr[] = new int[] {12, 35, 1, 10, 34, 81};
    Integer[] arr = {10, 54, 3, 20, 98, 56, 73, 66};         //for using collections 
    
    System.out.println( "Third Largest using method :  " + thirdLargest(arr));   // method call
    System.out.println("*********************************************************************************");

    int size = arr.length;
    System.out.println("Size of the array are : " + size);

    Arrays.sort(arr); // Sorts the array in ascending order( smallest to largest)
    System.out.println("Sorted array: " + Arrays.toString(arr));
    if (arr.length >= 2) {
            System.out.println("Second Largest Element in Ascending order : " + arr[1]);
        } else {
            System.out.println("Array does not have enough elements.");
        }

    System.out.println("*********************************************************************************");

    Arrays.sort(arr, Collections.reverseOrder());  // Works for Integer[] ,sort array for descending order (largest to smallest)
    System.out.println("Sorted in descending order: " + Arrays.toString(arr));

        if (arr.length >= 2) {
            System.out.println("Second Largest Element in Descending order : " + arr[1]);
        } else {
            System.out.println("Array does not have enough elements.");
        }

    System.out.println("*********************************************************************************");


        //Third largest element in an array of distinct elements
        Arrays.sort(arr,Collections.reverseOrder());
        System.out.println("Sorted array in descending order : " +Arrays.toString(arr));
        if(arr.length >=3){
            System.out.println("Third Largest Element: " + arr[2]);
        }else{
            System.out.println("No Output");
        }
    
    } 
    
      static int thirdLargest(Integer[] arr)  {  // Accept Integer[] directly
        int n = arr.length;
        if (n < 3) {
            throw new IllegalArgumentException("Array must have at least 3 elements");
        }
       
        Arrays.sort(arr);
        System.out.println("Sorting array : " + Arrays.toString(arr));
        return arr[n - 3];                   // Return the third largest element ( n - 3 = 8 - 3 = 5, so arr[5] is accessed so arr[5] = 66)

    }
}