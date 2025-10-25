import java.util.Arrays;

public class LeftRotateArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int n = arr.length;

        for(int r = 0; r < n; r++) {  // Perform multiple(n) rotations
            System.out.print("Rotation" + " " +  r + " : ");
            for(int i = 0; i < n; i++) {
                System.out.print(" "+ arr[(i + r) % n]);                   // Calculate the rotated index
            }
            System.out.println(); 
        }

       /*  int[] a={2,4,1,5,6};
        for(int i=0;i< a.length;i++){
            System.out.print(a[i]+ " ");
        }
        System.out.println();
        rotate(a);
        System.out.println("Rotation of array by just once" + Arrays.toString(a));
        for(int i=0;i< a.length;i++){
          //  System.out.print(a[i]+ " ");
        } */
    }

   /*  public static void rotate(int[] a ){    // rotate array by just once 
        int temp= a[0];            //firstly store 0th index element here ,a[i] present element 
        for(int i=1;i< a.length;i++){
            a[i-1] = a[i];
        }
        a[a.length-1] = temp;
    } */
}
