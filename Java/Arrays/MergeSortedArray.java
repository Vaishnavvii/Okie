/*
Platform : LeetCode
Problem : Merge Sorted Array
Difficulty : Easy
Topic : Array, Two Pointers, Sorting
Time Complexity : O(m + n) - Single pass from right to left
Space Complexity : O(1) - In-place modification
*/

public class MergeSortedArray {
    public static void mergeSortedArray(int[] nums1, int m, int[] nums2, int n) {

        int p1 = m - 1;
        int p2 = n - 1;

        int p = m + n - 1;

        while(p1 >= 0 && p2 >= 0) {
            if(nums1[p1] > nums2[p2]) {
                nums1[p] = nums1[p1];
                p1--;
            } else {
                nums1[p] = nums2[p2];
                p2--;
            }

            p--;
        }

        while(p2 >= 0){
            nums1[p] = nums2[p2];
            p2--;
            p--;
        }
    }

    // Main method to test the code locally
    public static void main(String[] args) {
        // Test Case 1: Standard merge
        int[] nums1 = {1, 2, 3, 0, 0, 0};
        int m = 3;
        int[] nums2 = {2, 5, 6};
        int n = 3;
        mergeSortedArray(nums1, m, nums2, n);
        System.out.println("Test 1 Output: " + java.util.Arrays.toString(nums1)); 
        // Expected: [1, 2, 2, 3, 5, 6]

        // Test Case 2: nums2 is empty
        int[] nums1_2 = {1};
        int m2 = 1;
        int[] nums2_2 = {};
        int n2 = 0;
        mergeSortedArray(nums1_2, m2, nums2_2, n2);
        System.out.println("Test 2 Output: " + java.util.Arrays.toString(nums1_2)); 
        // Expected: [1]

        // Test Case 3: nums1 is empty (only holds trailing zeros)
        int[] nums1_3 = {0};
        int m3 = 0;
        int[] nums2_3 = {1};
        int n3 = 1;
        mergeSortedArray(nums1_3, m3, nums2_3, n3);
        System.out.println("Test 3 Output: " + java.util.Arrays.toString(nums1_3)); 
        // Expected: [1]
    }
}
