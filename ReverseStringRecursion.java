public class ReverseStringRecursion {
    public static void main(String[] args) {
        String input = "RASIKA";
        String reversed = reverse(input);
        System.out.println("Reversed string: " + reversed);
    }

      // Recursive method to reverse string
    static String reverse(String str) {
        if (str.isEmpty()) {   // base condition
            return str;
        }
        return reverse(str.substring(1)) + str.charAt(0);
    }
}
