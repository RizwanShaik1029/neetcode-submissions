class Solution {
    public int characterReplacement(String s, int k) {
        int[] ar = new int[26];
        int max=0,left=0,maxLen=0;
        for(int right=0;right<s.length();right++)
        {
            ar[s.charAt(right)-'A']++;
            max = Math.max(max,ar[s.charAt(right)-'A']);
            while(((right-left+1)-max) > k)
            {
                ar[s.charAt(left)-'A']--;
                left++;
            }
            maxLen = Math.max(maxLen,(right-left+1));
        }
        return maxLen;
    }
}
