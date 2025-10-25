import java.util.Arrays;

class SecondSmallestElemt{
    public static void main (String[] args) {
      int arr[] = {43,22,11,90,56,33};
      Arrays.sort(arr);

      System.out.println("Second smallest element : " + arr[1]);


//Second approach :
int min = Integer.MAX_VALUE;
int second_min = Integer.MAX_VALUE;
for(int i =0 ;i<arr.length;i++){
    if(arr[i] < min){
        second_min = min;
        min = arr[i];
    }else if(arr[i] < second_min){
        second_min=arr[i];
    }
}
 System.out.println("Second smallest element : " + second_min);
    }
}