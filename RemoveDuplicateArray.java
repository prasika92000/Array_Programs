import java.util.List;
import java.util.ArrayList;
import java.util.Set;
import java.util.HashSet;
import java.util.stream.Collectors;
import java.util.Arrays;

public class RemoveDuplicateArray {
    public static void main(String[] args) {
        /* int[] ar ={2,2,3,3,4,6,6,6,6};                //sorted array
        System.out.println("Array elements : " + Arrays.toString(ar));
        int newLength = removeDuplicate(ar);
        for(int i =0;i< newLength ;i ++){
             System.out.print(ar[i] + " ");
        } */

        int[] arr = {12, 11, 40, 12, 5, 6, 5, 40, 12, 11,12,5, 5,5};    //unsorted array
         List<Integer> duplicateElementsList = findDuplicates(arr);        
        for (int x : duplicateElementsList) {
            System.out.print(x + " ");
        }
        System.out.println(" " + "******************************");

        //How To Remove Duplicates element using Hashset and java stream 
        List<String> list = new ArrayList<>();
        list.add("Mango");
        list.add("apple");
        list.add("Orange");
        list.add("Mango");
        list.add("apple");
        list.add("Chiko");
        list.add("apple");
        list.add("Mango");
        list.add("Watermelon");
        list.add("Orange");
        list.add("Orange");
        list.add("apple");

       // 1. Removing duplicates using HashSet (order not preserved)
        Set<String> set = new HashSet<>(list);      // hashset automatically removes duplicate element due to its property of storing unique elelment
        System.out.println(set);
        System.out.println("Using HashSet (unique, unordered): " + set);

        // 2. Removing duplicates using Stream API (order preserved)
        List<String> uniqueList = list.stream().distinct().collect(Collectors.toList());
        System.out.println("Using Stream API (unique, ordered): " + uniqueList);
        /* Using HashSet (unique, unordered): [Mango, Orange, Chiko, Watermelon, apple] 
        Using Stream API (unique, ordered): [Mango, apple, Orange, Chiko, Watermelon]   */

  /*   *******************************************************************************************************
        list.add("Mango");
        list.add("apple");
        list.add("Orange");
        list.add("Mango");
        list.add("APPLE");
        list.add("Chiko");
        list.add("apple");
        list.add("MANGO");
        list.add("Watermelon");
        list.add("Orange");
        list.add("ORANGE");
        list.add("apple");
         // Case-insensitive duplicate removal using LinkedHashSet
        Set<String> lowerCaseSet = new HashSet<>();
        List<String> uniqueList = list.stream()
                .filter(s -> lowerCaseSet.add(s.toLowerCase())) // Only allow first occurrence of each lowercase word
                .collect(Collectors.toList());
        System.out.println("Case-Insensitive Unique Elements (order preserved): " + uniqueList);      // "Mango", "mango", "MANGO" are treated as the same.
         */
    }


    //How To Remove Duplicates From UnSorted Array
         static List<Integer> findDuplicates(int[] arr) {
        List<Integer> list = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {   // this loop pick one element 
            for (int j = i + 1; j < arr.length; j++) {   // this loop pic next element
                if (arr[i] == arr[j]) {
                    // Check if the duplicate element is already in res
                    if (!list.contains(arr[i])) {
                        list.add(arr[i]);
                    }
                    break; 
                }
            }
        }
         return list;
        } 

    //How To Remove Duplicates From Sorted Array
   /*  static int removeDuplicate (int[] ar){
        int rd=0;     // will help me to check if the element arr[i] is pointing is it already present or not 

        for(int i=1;i<ar.length;i++){
            if(ar[rd] != ar[i]){
                rd ++;
                ar[rd] = ar[i];
            }
        }
        return rd + 1;    //newLength 
    } */
    }
    


   

