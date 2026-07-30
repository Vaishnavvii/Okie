/*
Platform : LeetCode
Problem : Find the Index of the First Occurrence in a String
Difficulty : Easy
Topic : Two Pointers, String, String Matching
Time Complexity : O((N - M + 1) * M) where N is haystack length and M is needle length
Space Complexity : O(M) due to substring creation
*/

public class StringStr {
    public static int strStr(String haystack, String needle) {
        int hLen = haystack.length();
        int nLen = needle.length();

        if(nLen > hLen) {
            return -1;
        }

        for(int i = 0; i <= hLen - nLen; i++){
            if(haystack.substring(i, i + nLen).equals(needle)) {
                return i;
            }
        }

        return -1;
    }
    // Main method to test the code locally
    public static void main(String[] args) {
        // Test Case 1: Needle occurs at the beginning
        String haystack1 = "sadbutsad";
        String needle1 = "sad";
        System.out.println("Test 1 Output: " + strStr(haystack1, needle1)); // Expected: 0

        // Test Case 2: Needle does not exist in haystack
        String haystack2 = "leetcode";
        String needle2 = "leeto";
        System.out.println("Test 2 Output: " + strStr(haystack2, needle2)); // Expected: -1

        // Test Case 3: Needle occurs in the middle
        String haystack3 = "hello";
        String needle3 = "ll";
        System.out.println("Test 3 Output: " + strStr(haystack3, needle3)); // Expected: 2
    }
}
