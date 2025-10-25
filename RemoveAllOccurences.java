public class RemoveAllOccurences {
    public static void main(String[] args) {
        //Remove All Occurrences of an Element in an Array
        /* Input: arr[] = [3, 2, 2, 3], ele = 3
        Output: 2
Explanation: The answer is 2 because there are 2 elements which are not equal to 3 and arr[] will be modified 
such that the first 2 elements contain the elements which are not equal to 3 and remaining 
elements can contain any element. So, modified arr[] = [2, 2, _, _] */

        int[] arr = {3,2,2,3};
        int val= 3;
        System.out.println(removeElement(arr, val));

    }

    public static int removeElement(int[] arr, int val){
        int count =0;     //save all the number of element except val i.e 3
        for(int i =0;i<arr.length;i++){
            if(arr[i] != val){
                arr[count] =arr[i];
                count++;
            }
        }
        return count;
        
    }
}
