public class MoveZeroToEnd {
     public static void main(String[] args) {
    //How to Move all zeros to end of an array
    // Z -> always stick to zero element
    //NZ - > to find nonzero element

    int[] a = {0, 10,0,12,7,0,9, 3, 12,0};
    int size = a.length;

        if(size == 0 || size == 1) {
            return; // Nothing to do if array is empty or has 1 element
        }

        int nz = 0; // Non-zero tracker
        int z = 0;  // Zero tracker

    for(int i =0;i < a.length;i++){
        if(a[nz] != 0){
            // Swap non-zero element with zero element
            int temp = a[nz];
            a[nz] = a[z];
            a[z] = temp;
            System.out.println("Swapped: " + a[z] + " with " + a[nz]);
            nz++;
            z++;
        }else{
            nz++;
        }
    }
    System.out.print("Array after moving zeros to end: ");
        for(int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
    }
}
