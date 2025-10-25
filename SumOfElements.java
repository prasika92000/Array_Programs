public class SumOfElements {
    public static void main(String[] args) {
        int[] a= new int[] {4,5,3,2,1,0,2};
        int sum = 0;

       /*  for(int i=0;i < a.length;i++){
            sum= sum + a[i];
        }
        System.out.println("Sum of all the elements in array : " +sum);

 */
        //enhanced for loop 
        for(int x : a){
             sum= sum + x;
        }
        System.out.println("Sum of all the elements in array : " +sum);

    }
}
