public class MissingNoInArray {
    public static void main(String[] args) {
        //array should not have duplicates
        //array no need to be in sorted order
        //values should be in range

        int[] arr={1,2,4};
        //1+2+3+5=11   - sum sum of all the elements in array
        //1+2+3+4+5=15  - actual_sum  sum of all the elements in a range i.e 1 to 5 
        //formula to calculate actual sum = n*(n+1)/2
        //missing no = actual_sum - sum1 
        
        System.out.println("Missing Number: " + missingNumber(arr));
        


    }
    public static int missingNumber(int[] arr){
        int sum = 0;
        int max = arr[0]; // Find maximum number (n)
       
       for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
            if (arr[i] > max) {
                max = arr[i]; // Get the actual max value
            }
        }
        System.out.println("Sum of all the elements : " + sum);
        System.out.println("Maximum element (n) : " + max);

        int actual_sum = (max * (max + 1)) / 2; // Sum of 1 to n
        System.out.println("Actual Sum of 1 to " + max + " : " + actual_sum);

        int missingSum = actual_sum - sum;
        return missingSum;
    }
}

/* Initial Values:
- arr = {1, 2, 4}
- sum = 0
- max = arr[0] = 1

Loop Execution:
Iteration 1 (i = 0):
- arr[i] = 1
- sum = 0 + 1 = 1
- arr[i] > max → 1 > 1 → false → max stays 1

Iteration 2 (i = 1):
- arr[i] = 2
- sum = 1 + 2 = 3
- 2 > max (1) → true → max = 2

Iteration 3 (i = 2):
- arr[i] = 4
- sum = 3 + 4 = 7
- 4 > max (2) → true → max = 4

After Loop:
- Final sum = 7
- Final max = 4
- actual_sum = 4 * (4 + 1) / 2 = 4 * 5 / 2 = 10
- missingSum = actual_sum - sum = 10 - 7 = 3 */



