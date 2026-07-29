/*
Platform : LeetCode
Problem : Two Sum
Difficulty : Easy
Topic : Arrays , HashMap
Time Complexity : O(n)
Space Complexity : O(n)
*/
import java.util.HashMap;
import java.util.Arrays;

public class TwoSum {
    public static int[] twoSum(int[] nums, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
           int currentNum = nums[i];

           int requiredNum = target - currentNum;

           if(map.containsKey(requiredNum)) {
                return new int[] {map.get(requiredNum), i};
           }

           map.put(currentNum, i);
        }

        return new int[] {};
    }

    public static void main(String[] args) {

        // int[] nums = {2, 7, 11, 15};
        // int target = 9;

        int[] nums = {3, 2, 4};
        int target = 6;
        
        System.out.println(Arrays.toString(twoSum(nums, target)));
    }
}