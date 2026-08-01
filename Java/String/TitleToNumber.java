/*
Platform : LeetCode
Problem : Excel Sheet Column Number 
Difficulty : Easy
Topic : Math, String
Time Complexity : O(n) where n is the length of columnTitle
Space Complexity : O(1)
*/

public class TitleToNumber {
    public static int titleToNumber(String columnTitle){
        int result = 0;

        for(int i = 0; i < columnTitle.length(); i++){
            char c = columnTitle.charAt(i);
            int value = c - 'A' + 1;
            result = result * 26 + value;
        }

        return result;
    }

    // Main method to test the code locally
    public static void main(String[] args) {
        // Test Case 1: Single letter
        String title1 = "A";
        System.out.println("Test 1 (\"A\"): " + titleToNumber(title1)); // Expected: 1

        // Test Case 2: Double letter
        String title2 = "AB";
        System.out.println("Test 2 (\"AB\"): " + titleToNumber(title2)); // Expected: 28

        // Test Case 3: Multiple letters
        String title3 = "ZY";
        System.out.println("Test 3 (\"ZY\"): " + titleToNumber(title3)); // Expected: 701
    }
}
