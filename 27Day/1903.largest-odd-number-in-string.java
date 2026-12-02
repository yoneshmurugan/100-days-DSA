/*
 * @lc app=leetcode id=1903 lang=java
 *
 * [1903] Largest Odd Number in String
 *
 * https://leetcode.com/problems/largest-odd-number-in-string/
 */

// @lc code=start
class Solution {
    public String largestOddNumber(String num) {
     for (int i = num.length() - 1; i >= 0; i--) {
            if (Character.getNumericValue(num.charAt(i)) % 2 != 0) {
                return num.substring(0, i + 1);
            }
        }
        
        return "";
    }
}
// @lc code=end
