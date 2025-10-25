import java.util.ArrayList;
import java.util.List;
 
/* Input: arr[] = [14, 15, 20, 30, 31, 45], lower = 10, upper = 50
Output: [[10, 13], [16, 19], [21, 29], [32, 44], [46, 50]]
Explanation: These ranges represent all missing numbers between 10 and 50 not present in the array

solution:
# Traverse nums array from o -nums.length (i)
# Keep a next_num counter variable and init it to lower
# If next_num == nums[i] then increment i              
# Also set next_num = next_num +1
# Else
# Set the missing range start to next_num
# Now to find the missing range end just set it to nums[i]-1
# Now add the missing range to result and continue
# Finally if nums array leaves any numbers before uppoer bound
# include them in the range
*/

public class MissingRanges {
    public static List<String> findMissingRanges(int[] nums, int lower, int upper) {
        List<String> result = new ArrayList<>();
        int nextNum = lower;                                   // Initialize next_num to lower

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == nextNum) {                          // If current number matches nextNum, just move to next element i.e - nextNum ahead
                nextNum++;
            } else if (nums[i] > nextNum) {
                result.add(formatRange(nextNum, nums[i] - 1));                      // Missing range detected from nextNum to nums[i] - 1
                nextNum = nums[i] + 1;                                              // Update nextNum for next iteration
            }
            // If nums[i] < nextNum, just skip since it's below the range
        }
        // After the loop, if there's still a gap till upper
        if (nextNum <= upper) {
            result.add(formatRange(nextNum, upper));
        }
        return result;
    }

    private static String formatRange(int start, int end) {                         // Helper to format the range
       if (start == end) {
        return String.valueOf(start); // If start and end are the same, return the single number
        } else {
            return start + "->" + end; // Otherwise, return the range in "start->end" format
            }
    }

    public static void main(String[] args) {
        int[] nums = {14, 15, 20, 30, 31, 45};
        int lower = 20, upper = 50;
        List<String> missingRanges = findMissingRanges(nums, lower, upper);
        System.out.println("Missing Ranges: " + missingRanges);
    }
}
