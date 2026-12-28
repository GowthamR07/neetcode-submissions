class Solution {
    public boolean checkInclusion(String s1, String s2) {
        // need array to track the character frequencies of s1 string 
        int[] need=new int[26];
        // have array to track the character frequencies of s2 string
        int[] have=new int[26];
        //length of s1
        int m=s1.length();
        //length of s2
        int n=s2.length();
        for(char c:s1.toCharArray()) need[c-'a']++;
        // left pointer initially pointing to the first index
        int left=0;
        // right pointer to traverse from first index to last index
        for(int right=0;right<n;right++){
            have[s2.charAt(right)-'a']++;
            while(right-left+1>m){
                have[s2.charAt(left)-'a']--;
                left++;
            }
            // s1 will be s2's permutation when character frequency of s1 matches the s2 string order dont matter ( similar concept to anagram)
            if(Arrays.equals(need,have)) return true;
        }
        // if traversed entire array without returning true then we need to return false;
        return false;
    }
}
