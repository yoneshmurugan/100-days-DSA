/*
 * @lc app=leetcode id=796 lang=java
 *
 * [796] Rotate String
 *
 * https://leetcode.com/problems/rotate-string/
 */

// @lc code=start
class Solution {
    public boolean rotateString(String s, String goal) {
        if(s.length() != goal.length()){
            return false;}
        String twos = s+s;
        return twos.contains(goal);
        
    }
}
// @lc code=end
