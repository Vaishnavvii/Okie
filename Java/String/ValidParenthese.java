/*
Platform : LeetCode
Problem : Valid Parentheses 
Difficulty : Easy
Topic : String, Stack
Time Complexity : O(n)
Space Complexity : O(n)
*/

import java.util.*;

public class ValidParenthese {
    public static boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();

        for(char c : s.toCharArray()){
            if(c == '(') {
                stack.push(')');
            } else if (c == '[') {
                stack.push(']');
            } else if (c == '{') {
                stack.push('}');
            } else {

                if(stack.isEmpty() || stack.pop() != c) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }
    // Main method to test the code locally
    public static void main(String[] args) {
        // Test Case 1: Simple valid brackets
        String s1 = "()";
        System.out.println("Test 1 (\"()\"): " + isValid(s1)); // Expected: true

        // Test Case 2: Multiple valid types
        String s2 = "()[]{}";
        System.out.println("Test 2 (\"()[]{}\"): " + isValid(s2)); 

        // Test Case 3: Mismatched brackets
        String s3 = "(]";
        System.out.println("Test 3 (\"(]\"): " + isValid(s3)); 

        // Test Case 4: Correct types but wrong order
        String s4 = "([)]";
        System.out.println("Test 4 (\"([)]\"): " + isValid(s4)); 
        // Test Case 5: Nested valid brackets
        String s5 = "{[]}";
        System.out.println("Test 5 (\"{[[]]}\"): " + isValid(s5)); 
    }
}
