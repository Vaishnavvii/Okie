/*
Platform : LeetCode
Problem : Valid Palindrome (LeetCode 125)
Difficulty : Easy
Topic : Two Pointers, String
Time Complexity : O(n)
Space Complexity : O(1)
*/

public class ValidPalindrome {
    public static boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while(left < right) {

            while(left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }

            while(left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }

            if(Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    public static void main(String[] args) {

        String s1 = "A man, a plan, a canal: Panama";
        System.out.println("Test 1 : " + isPalindrome(s1));

        String s2 = "race a car";
        System.out.println("Test 2 : " + isPalindrome(s2));

        String s3 = " ";
        System.out.println("Test 3 : " + isPalindrome(s3));
    }
}
