/*
Platform : LeetCode
Problem : Length of Last Word
Difficulty : Easy
Topic : String
Time Complexity : O(n) - Single pass from end of string
Space Complexity : O(1) - Constant auxiliary space
*/

public class LengthOfLastWord {
    public static int lengthOfLastWord(String s) {

        int length = 0;
        int i = s.length() - 1;

        while(i >= 0 && s.charAt(i) == ' ') {
            i--;
        }

        while(i >= 0 && s.charAt(i) != ' ') {
            length++;
            i--;
        }
        return length;
    }

    // Main method to test the code locally
    public static void main(String[] args) {
        // Test Case 1: Standard space-separated words
        String s1 = "Hello World";
        System.out.println("Test 1 (\"Hello World\"): " + lengthOfLastWord(s1)); // Expected: 5

        // Test Case 2: Trailing spaces at the end
        String s2 = "   fly me   to   the moon  ";
        System.out.println("Test 2 (\"   fly me   to   the moon  \"): " + lengthOfLastWord(s2)); // Expected: 4

        // Test Case 3: Multiple spaces between words
        String s3 = "luffy is still joyboy";
        System.out.println("Test 3 (\"luffy is still joyboy\"): " + lengthOfLastWord(s3)); // Expected: 6
    }
}
