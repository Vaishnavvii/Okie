/*
Platform : LeetCode
Problem : Search Insert Position
Difficulty : Easy
Topic : Arrays, Binary Search
Time Complexity : O(log n)
Space Complexity : O(1)
*/

public class SearchInsert {
     public static int searchInsert(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while(left <= right){
            int mid = left + (right - left) / 2;

            if(nums[mid] == target) {
                return mid;
            }
            else if(nums[mid] < target) {
                left = mid + 1;
            }
            else {
                right = mid - 1;
            }
        }
        return left;
     }
     
     public static void main(String[] args){
        int[] nums = {1, 3, 5, 6};

        System.out.println("Target 5 Index: " + searchInsert(nums, 5));

        System.out.println("Target 2 Index: " + searchInsert(nums, 2));

        System.out.println("Target 7 Index: " + searchInsert(nums, 7));

        System.out.println("Target 0 Index: " + searchInsert(nums, 0));
     }
}
