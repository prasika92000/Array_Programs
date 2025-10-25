public class CheckSortedArray{
    public static void main(String[] args){
        int [] arr ={2,5,8,9,11};
        System.out.println("Array is Sorted or Not ? " + presentArray(arr));
    }

    static boolean presentArray(int[] arr){
        for(int i=1;i<arr.length;i++){
            if(arr[i]<arr[i-1]) {
                return false;
            }                            //arr[i] means current element , arr[i-1] means previous element
        }
        return true;
    } 
}