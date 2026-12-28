class Solution {
    public int characterReplacement(String s, int k) {
        int[] count=new int[26];
        int left=0,best=0;
        // we need to traverse right from 0 to last character in the string
        for(int right=0;right<s.length();right++){
            // expanding the window to explore(the longest length)
           count[s.charAt(right)-'A']++;
           int paint=(right-left+1)-mostCommon(count);
           // when the window is invalid we need to shrink the window
           while(paint>k){
            count[s.charAt(left)-'A']--;
            left++;
            paint=(right-left+1)-mostCommon(count);
           }
           best=Math.max(best,right-left+1);
        }
        return  best;
    }
    public int mostCommon(int[] count){
        int max=0;
        for(int c:count){
            max=Math.max(max,c);
        }
        return max;
    }
}
