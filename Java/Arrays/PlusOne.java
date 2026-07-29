/*
Platform : LeetCode
Problem : Plus One
Difficulty : Easy
Topic : Arrays, Math
Time Complexity : O(n)
Space Complexity : O(1) auxiliary (O(n) only in worst case when all digits are 9)
*/

public class PlusOne {
    public static int[] plusOne(int[] digits){
        int n = digits.length;

        for(int i = n - 1; i >= 0; i--){

            if(digits[i] < 9){
                digits[i]++;
                return digits;
            }
            digits[i] = 0;
        }

        int[] result = new int[n + 1];
        result[0] = 1;

        return result;
    }
    public static void main(String[] args){

        int[] test1 = {1, 2, 3};
        System.out.println("Test 1 Input: [1, 2, 3] _> Output :" + " " + java.util.Arrays.toString(plusOne(test1))); // Expected: [1, 2, 4] 

        int[] test2 = {4, 3, 2, 1};
        System.out.println("Test 2 Input: [4, 3, 2, 1] _> Output :" + " " + java.util.Arrays.toString(plusOne(test2))); // Expected: [4, 3, 2, 2]       

        int[] test3 = {9, 9, 9};
        System.out.println("Test 3 Input: [9, 9, 9] _> Output :" + " " + java.util.Arrays.toString(plusOne(test3))); // Expected: [1, 0, 0, 0]
    }
}
