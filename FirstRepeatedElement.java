import java.util.HashSet;

public class FirstRepeatedElement {
    public static void main(String[] args) {
        int[] arr = { 10, 5, 3, 4, 3, 5, 6 };
      
        System.out.println("Using normal brute force or Naive Approach :: ************");
         // Finding the index of first repeating element
        int index = firstRepeatingElement(arr);
        // Checking if any repeating element is found or not
        if (index == -1) {
            System.out.println("No repeating element found!");
        }
        else {
            System.out.println("First repeating element is " + arr[index] + " at index : " + index);
        }

        System.out.println("Using Hashset Approach :: ************");
        int index1 = firstRepeatingElement1(arr);
        // Checking if any repeating element is found or not
        if (index1 == -1) {
            System.out.println("No repeating element found!");
        }
        else {
            System.out.println("First repeating element is " + arr[index1] + " at index : " + index1);
        }

   }

    static int firstRepeatingElement(int[] arr) {
        for (int i = 0; i < arr.length; i++) {                   //  to check for repeating elements
            for (int j = i + 1; j < arr.length; j++) {
                // If a repeating element is found, return its index
                if (arr[i] == arr[j]) {
                    return i;
                }
            }
        }
        return -1;              //  If no repeating element is found, return -1
    }

     static int firstRepeatingElement1(int[] arr) {
        HashSet<Integer> set = new HashSet<>();
        // If an element is already present, return it
        // else insert it
        int minIndex = Integer.MAX_VALUE;
        
        for (int i = arr.length - 1; i >= 0; i--) {
        if (set.contains(arr[i])) {
            minIndex = i;
        }
        set.add(arr[i]);
    }

    if(minIndex == Integer.MAX_VALUE) {
        return -1;  // No repeating element found
    } else {
        return minIndex;  // Return index of first repeating element
    }
    }
}
