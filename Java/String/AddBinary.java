/*
Platform : LeetCode
Problem : Add Binary
Difficulty : Easy
Topic : Math, String, Bit Manipulation, Two Pointers
Time Complexity : O(max(N, M)) where N and M are lengths of strings a and b
Space Complexity : O(max(N, M)) for storing the result in StringBuilder
*/

public class AddBinary {
    public static  String addBinary(String a, String b) {
        StringBuilder result = new StringBuilder();
        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;

        while(i >= 0 || j >= 0 || carry > 0){
            int sum = carry;

            if(i >= 0) {
                sum += a.charAt(i) - '0';
                i--;
            }
            if(j >= 0) {
                sum += b.charAt(j) - '0';
                j--;
            }

            result.append(sum % 2);
            carry = sum / 2;
        }

        return result.reverse().toString();
    }

    // Main method to test the code locally
    public static void main(String[] args) {
        // Test Case 1: Simple binary addition without carry-over at the end
        String a1 = "11", b1 = "1";
        System.out.println("Test 1 Output: " + addBinary(a1, b1)); // Expected: "100"

        // Test Case 2: Binary addition with multiple carries
        String a2 = "1010", b2 = "1011";
        System.out.println("Test 2 Output: " + addBinary(a2, b2)); // Expected: "10101"

        // Test Case 3: Unequal lengths
        String a3 = "0", b3 = "0";
        System.out.println("Test 3 Output: " + addBinary(a3, b3)); // Expected: "0"
    }
}