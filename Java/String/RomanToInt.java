/*
Platform : LeetCode
Problem : Roman to Integer
Difficulty : Easy
Topic : Hash Table, Math, String
Time Complexity : O(n)
Space Complexity : O(1) - HashMap size is fixed (7 key-value pairs)
*/
import java.util.HashMap;

public class RomanToInt {
    public static int romanToInt(String s) {
        
        HashMap<Character, Integer> map = new HashMap<>();
        map.put('I', 1);
        map.put('V', 5);
        map.put('X', 10);
        map.put('L', 50);
        map.put('C', 100);
        map.put('D', 500);
        map.put('M', 1000);

        int total = 0;
        int n = s.length();

        for(int i = 0; i < n; i++){
            int currentVal = map.get(s.charAt(i));

            if(i < n - 1 && currentVal < map.get(s.charAt(i + 1))) {
                total -= currentVal;
            } else {
                total += currentVal;
            }
        }

        return total;
    }

    public static void main(String[] args) {
        String s1 = "III";
        System.out.println("Test 1 : " + romanToInt(s1));

        String s2 = "IV";
        System.out.println("Test 2 : " + romanToInt(s2));

        String s3 = "IX";
        System.out.println("Test 3 : " + romanToInt(s3));

    }
}