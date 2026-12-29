class Solution {
    public String minWindow(String s, String t) {
        /*both freq array it will include both capital and small letters(AtoZ and atoz) */
        int[] have=new int[128];
        int[] need=new int[128];
        int startIndex=-1;
        for(char c:t.toCharArray()) need[c]++;
        int left=0,minLen=Integer.MAX_VALUE;
        for(int right=0;right<s.length();right++){
            have[s.charAt(right)]++;
            // we need to check whether both character frequency 
            while(HasAll(have,need)){
                // if both frequencies matched then we need minimum window as per condition
                if(right-left+1<minLen){
                    minLen=right-left+1;
                    startIndex=left;
                }
                 have[s.charAt(left)]--;
                    left++;
            }
        }
        return minLen==Integer.MAX_VALUE?"":s.substring(startIndex,startIndex+minLen);
    }
    public boolean HasAll(int[] have,int[] need){
        for(int i=0;i<128;i++){
            if(have[i]<need[i]) return false;
        }
        return true;
    }
}
