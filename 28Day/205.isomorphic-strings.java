/*
 * @lc app=leetcode id=205 lang=java
 *
 * [205] Isomorphic Strings
 *
 * https://leetcode.com/problems/isomorphic-strings/
 */

// @lc code=start
class Solution {
    public boolean isIsomorphic(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        Map<Character, Character> forward = new HashMap<>();
        Map<Character, Character> reverse = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char source = s.charAt(i);
            char target = t.charAt(i);
            if (forward.containsKey(source)
                    && forward.get(source) != target) {
                return false;
            }
            if (reverse.containsKey(target)
                    && reverse.get(target) != source) {
                return false;
            }
            forward.put(source, target);
            reverse.put(target, source);
        }
        return true;
    }
}
// @lc code=end
