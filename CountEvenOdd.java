public class CountEvenOdd {
    public static void main(String[] args) {
        int[] numbers = {9,5,2,4,66};
      

        /* for(int i=0;i < numbers.length ; i++){
            if (numbers[i] % 2 == 0) {
                System.out.println("Even Numbers are : " + numbers[i]);
             }else if (numbers[i]%2 != 0 ) {
                System.out.println("Odd numbers are : " + numbers[i] );
                
             }

             }
        } */
       System.out.println("Even Numbers are : " );
       for(int i=0;i < numbers.length ; i++){
            if (numbers[i] % 2 == 0) {
                System.out.println(numbers[i]);
            }
        }

       System.out.println("Odd numbers are  : " );
       for(int i=0;i < numbers.length ; i++){
            if (numbers[i] % 2 != 0) {
                System.out.println(numbers[i]);
            }
        }
    }
}

