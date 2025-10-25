public class CopyArray {
    //copy all elements of one array into another array
    public static void main(String[] args) {
        int[] arr1= new int[] {1,3,5,4,8}; //initialize first array
        //initialize other array with the same size as arr1
        int[] arr2=new int[arr1.length];
        for(int i=0;i<arr1.length;i++){  //copying all elements of arr1 to arr2
            arr2[i] = arr1[i];
        }

        System.out.print("Diaplay element of second array");
        for(int i=0;i<arr2.length;i++){
            System.out.println(arr2[i] +" " );
        }

    }
}