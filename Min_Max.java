import java.util.Arrays;
class Min_Max{
    public static void main (String[] args){

        int abc[] = new int[] {10,54,3,20,98,56,73,66};
        System.out.println(Arrays.toString(abc));

        int max = abc[0];
        int min = abc[0];

       /*   for (int i= 1 ; i < abc.length ; i++){
            if (abc[i] > max) {
                max = abc[i];
            }
            if(abc[i] < min){
                min = abc[i];
            }   
        }*/

        // enhanced for loop 
        for (int x : abc){
            if (x > max){
                max = x;
            }
            if (x < min){
                min = x;
            }
        } 
        System.out.println("Minimum: " + min);
        System.out.println("Maximum: " + max);
    }
}