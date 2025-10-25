public class SubArrayOfArray {
    public static void main(String[] args) {
// subarray contains elements that are next to each other in the original array ,array is contigious 
/* i - j
0 - 0   1
0 - 1   1 2
0 - 2   1 2 3
0 - 3   1 2 3 4
0 - 4   1 2 3 4 5
1 - 1   2
1 - 2   2 3
1 - 3   2 3 4
1 - 4   2 3 4 5
2 - 2   3
2 - 3   3 4
2 - 4   3 4 5
3 - 3   4
3 - 4   4 5
4 - 4   5 */

//i tell where to start
//j tell where to stop 
//k prints everthing from i to j

   int[] a ={1,2,3,4,5};
   subArray(a);
    }

    public static void subArray(int[] a){
        for(int i=0;i <a.length;i++){
            for(int j = i ;j<a.length;j++){
                for(int k=i;k<=j; k++){            //k brgins from whereever i is ,where should k go -it go till j less than equal to j 
                    System.out.print(a[k] + " ");
                }
                System.out.println();
            }
        }
    }
}
