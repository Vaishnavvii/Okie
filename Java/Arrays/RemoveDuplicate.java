/*
Platform : LeetCode
Problem : Remove Duplicates from Sorted Array
Difficulty : Easy
Topic : Arrays, Two Pointers
Time Complexity : O(n)
Space Complexity : O(1)
*/

public class RemoveDuplicate {
    public static int removeDuplicates(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }

        int i = 0;
        for (int j = 1; j < nums.length; j++) {

            if (nums[j] != nums[i]) {
                i++;
                nums[i] = nums[j];
            }
        }
        return i + 1;
    }

    // Main method to test the code
    public static void main(String[] args) {
        int[] nums1 = { 1, 1, 2 };
        int k1 = removeDuplicates(nums1);
        System.out.print("Test 1 Output: " + k1 + ", nums = [");
        for (int i = 0; i < k1; i++) {
            System.out.print(nums1[i] + (i < k1 - 1 ? ", " : ""));
        }
        System.out.println("]"); // Expected: 2, nums = [1, 2]

        int[] nums2 = { 0, 0, 1, 1, 1, 2, 2, 3, 3, 4 };
        int k2 = removeDuplicates(nums2);
        System.out.print("Test 2 Output: " + k2 + ", nums = [");
        for (int i = 0; i < k2; i++) {
            System.out.print(nums2[i] + (i < k2 - 1 ? ", " : ""));
        }
        System.out.println("]"); // Expected: 5, nums = [0, 1, 2, 3, 4]
    }

}
