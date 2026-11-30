/*
 * @lc app=leetcode id=125 lang=java
 *
 * [125] Valid Palindrome
 *
 * https://leetcode.com/problems/valid-palindrome/
 */

// @lc code=start
class Solution {
    private boolean isAlphanumeric(char c){
        return (c>='a' && c<='z') || (c>='A' && c<='Z') || (c>='0' && c<='9');
    }
    private char toLowerCase(char c){
        if (c>='A' && c<='Z'){
            return (char) (c+32);
        }
        return c;
    }
    public boolean isPalindrome(String s) {

        int left=0;
        int right=s.length()-1;
        while (left<right){
            while (left<right && !isAlphanumeric(s.charAt(left))){
                left++;
            }
            while (left<right && !isAlphanumeric(s.charAt(right))){
                right--;
            }
            if (toLowerCase(s.charAt(left)) != toLowerCase(s.charAt(right))){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
// @lc code=end
