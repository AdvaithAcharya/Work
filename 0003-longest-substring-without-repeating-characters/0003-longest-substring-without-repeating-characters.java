import java.util.*;
class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[]lastseen=new int[128];
        Arrays.fill(lastseen,-1);
        int left=0;
        int maxLen=0;
        for(int right=0;right<s.length();right++){
            char ch=s.charAt(right);
            if(lastseen[ch]>=left){
                left=lastseen[ch]+1;
            }
            lastseen[ch]=right;
            maxLen=Math.max(maxLen,right-left+1);
        }
        return maxLen;
    }
}