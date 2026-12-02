/*
 * @lc app=leetcode id=14 lang=java
 *
 * [14] Longest Common Prefix
 *
 * https://leetcode.com/problems/longest-common-prefix/
 */

// @lc code=start
class Solution {
    public String longestCommonPrefix(String[] strs) {
        Arrays.sort(strs);
        String first = strs[0];
        String last = strs[strs.length-1];
        StringBuilder prefix= new StringBuilder();
        for (int i=0; i<first.length(); i++){
            if (first.charAt(i)==last.charAt(i)){
                prefix.append(first.charAt(i));
            }
            else {
                break;
            }
        }
        return prefix.toString();
    }
}
// @lc code=end
