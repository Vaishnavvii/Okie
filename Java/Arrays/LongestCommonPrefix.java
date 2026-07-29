/*
Platform : LeetCode
Problem : Longest Common Prefix
Difficulty : Easy
Topic : Strings, Horizontal Scanning
Time Complexity : O(S) where S is the sum of all characters in all strings
Space Complexity : O(1) auxiliary space
*/


public class LongestCommonPrefix {
    public static String longestCommonPrefix(String[] strs) {

        if(strs == null || strs.length == 0) {
            return "";
        }

        String prefix = strs[0];

        for(int i = 1; i < strs.length; i++){

            while(strs[i].indexOf(prefix) != 0){

                prefix = prefix.substring(0, prefix.length() - 1);

                if(prefix.isEmpty()){
                    return "";
                }
            }
        }

        return prefix;
    }

    // Main Method to test the code
    public static void main(String[] args) {
        
        // Test Case 1: Standard matching prefix
        String[] test1 = {"flower", "flow", "flight"};
        System.out.println("Test Case 1 Output: \"" + longestCommonPrefix(test1) + "\""); 

        // Test Case 2: No common prefix
        String[] test2 = {"dog", "racecar", "car"};
        System.out.println("Test Case 2 Output: \"" + longestCommonPrefix(test2) + "\""); 

        // Test Case 3: All identical words
        String[] test3 = {"java", "java", "java"};
        System.out.println("Test Case 3 Output: \"" + longestCommonPrefix(test3) + "\""); 
    }
}

