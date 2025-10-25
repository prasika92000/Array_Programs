import java.util.Scanner;

public class ConvertIntToString {
    public static void main(String[] args) {
        /* You are given an integer , you have to convert it into a string.
        Please complete the partially completed code in the editor. 
        If your code successfully converts  into a string  the code will print "Good job".
         Otherwise it will print "Wrong answer".can range between  to  inclusive.
         Sample Input 0
         100
         Sample Output 0
         Good job */

        Scanner sc = new Scanner(System.in);  
        int n = sc.nextInt();   // Read integer input

        // Convert integer to string
        String s = Integer.toString(n);

        // Check if the conversion was successful
        if(s.equals(String.valueOf(n))) {
            System.out.println("Good job");
        } else {
            System.out.println("Wrong answer");
        }

    }
    
}
