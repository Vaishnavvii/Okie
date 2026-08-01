/*
Platform : LeetCode
Problem : Excel Sheet Column Title
Difficulty : Easy
Topic : Math, String
Time Complexity : O(log26(N)) - number of digits in base-26 representation
Space Complexity : O(1) auxiliary (excluding output StringBuilder)
*/

public class ConvertToTitle {
    public static String convertToTitle(int columnNumber) {
        StringBuilder result = new StringBuilder();

        while(columnNumber > 0){
            columnNumber--;

            int rem = columnNumber % 26;
            result.append((char) ('A' + rem));

            columnNumber /= 26;
        }

        return result.reverse().toString();
    }

    public static void main(String[] args){

        int col1 = 1;
        System.out.println("Test 1 : " + convertToTitle(col1));

        int col2 = 28;
        System.out.println("Test 2 : " + convertToTitle(col2));

        int col3 = 701;
        System.out.println("Test 3 : " + convertToTitle(col3));
    }
}
