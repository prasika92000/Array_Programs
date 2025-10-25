import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

public class ReverseArray {
    public static void main(String[] args){
        int[] arr ={54,87,12,35,99};
        Integer[] xyz={47,1,98,2,8};

        for(int i =0;i < arr.length;i++){
            System.out.print(" " +arr[i]);
        }
        reverseArray(arr);
        System.out.println("Reversed Array: " + Arrays.toString(arr));
 

    //Approach 1 :
    for(int i= xyz.length-1;i>=0; i--){
        System.out.print(xyz[i]+ " ");
    } 

    //Approach 2 : using advanced array concept 
    /* Collections.reverse(Arrays.asList(xyz));      //here in this reverse method accepts list so to convert array into list by using asList()       

    for(int x : xyz){
        System.out.print(x+ " ");
    } */

    }

    static void reverseArray(int [] arr){
        int i=0;
        int j = arr.length-1;

        while(i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    } 
}
