class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set = new HashSet<>();
        int count = 0, max = 0, l = 0;
        for (int i = 0; i < s.length(); i++) {
            if (!set.contains(s.charAt(i))) {
                set.add(s.charAt(i));
            } else {
                max = Math.max(max,set.size());
                while(set.contains(s.charAt(i)))
                {
                    set.remove(s.charAt(l));
                    l++;
                }
                set.add(s.charAt(i));
                // l=0;
            }
            
        }
        max = Math.max(max,set.size());
        return max;
    }
}
