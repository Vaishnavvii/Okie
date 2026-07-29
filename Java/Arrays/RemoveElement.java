/*
Platform : LeetCode
Problem : Remove Element
Difficulty : Easy
Topic : Arrays, Two Pointers
Time Complexity : O(n)
Space Complexity : O(1)
*/

public class RemoveElement {
    public static int removeElements(int[] nums, int val){
        int k = 0;

        for(int i = 0; i < nums.length; i++){

            if(nums[i] != val) {
                nums[k] = nums[i];
                k++;
            }
        }

        return k;
    }

    public static void main(String[] args){
        int[] nums1 = {3,2,2,3};
        int val1 = 3;
        int k1 = removeElements(nums1, val1);
        System.out.println("Test 1 Output: " + k1 + ", nums = [");
        for(int i = 0; i < k1; i++) {
            System.out.print(nums1[i] + (i < k1 - 1 ? ", " : ""));
        }
        System.out.println("]");

        int[] nums2 = {0,1,2,2,3,0,4,2};
        int val2 = 2;   
        int k2 = removeElements(nums2, val2);
        System.out.println("Test 2 Output: " + k2 + ", nums = [");
        for(int i = 0; i < k2; i++) {
            System.out.print(nums2[i] + (i < k2 - 1 ? ", " : ""));
        }
        System.out.println("]");
        
    }
}
