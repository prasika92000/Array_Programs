import java.util.HashMap;

public class UniqueElement {
    /* Given an array of integers, every element in the array appears twice except for one element which appears only once. 
    The task is to identify and return the element that occurs only once.
        Examples: 
        Input:  arr[] = [2, 3, 5, 4, 5, 3, 4]
        Output: 2 
        Approach: XOR Method (Bit Manipulation)
        1 ^ 1 = 0 ; 0 ^ 0= 0; 0 ^ 1 = 1 ; 1 ^ 0 = 1 */
    public static void main(String[] args) {
       int[] nums = {5,2, 3, 5, 5, 3, 4,2}; // Unique number is 2
       System.out.println("Unique Number By Normal Approach : " +findUniqueElement(nums));
     
    
      HashMap<Integer, Integer> map = new HashMap<>();
        for (int num1 : nums) {
            if (map.containsKey(num1)) {
                map.put(num1, map.get(num1) + 1); // increase count
                } else {
                    map.put(num1, 1); // first time seen
                    }
                }
        for (int num : map.keySet()) {  //map.keySet() gives all the numbers you stored in the map (like 2, 3, 5, etc.)
            if (map.get(num) == 1) {
                System.out.println("Unique Number By XOR Approach: " + num);
            }
        }
    } 


    //normal approach
    static int findUniqueElement(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            int count = 0;

            for (int j = 0; j < n; j++) {   // Count the frequency of the element
                 if (arr[i] == arr[j]) {
                    count++;
                }
            }
             if (count == 1) {            // If the frequency of the element is one
                return arr[i];
            }
        }
        return -1;         // If no element exists at most once
    }
}
