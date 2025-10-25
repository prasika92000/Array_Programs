public class ElementExistInArray {
    public static void main(String[] args) {
        //Check if an element exists in array (linear search)
        int[] arr={10,20,60,40,30,80};
        int search_key = 40;
        boolean flag=false;

        for(int i=0;i<arr.length;i++){
            if(arr[i]==search_key){
                System.out.println("Element " + arr[i]+ " found at index : " +i); 
                flag=true;
                break;
            }
        }
        if (flag==false) {
            System.out.println("element not  found");
        }
    }
}
