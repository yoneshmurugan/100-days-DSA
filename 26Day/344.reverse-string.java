/*
 * @lc app=leetcode id=344 lang=java
 *
 * [344] Reverse String
 *
 * https://leetcode.com/problems/reverse-string/
 */

// @lc code=start
class Solution {
    public void reverseString(char[] s) {
        int right = s.length - 1;
        char[] newarr = new char[s.length];
        for (int i = 0; i < s.length; i++) {
            newarr[i] = s[right];
            right--;
        }
        for (int i = 0; i < s.length; i++) {
            s[i] = newarr[i];
        }
    }
}
// @lc code=end
