class Solution {
    public int maxArea(int[] heights) {
        /* We need a container with the most water, right? That's why first we are taking the widest container. We will place the left at the first position and the right at the last position. */
        int l=0,r=heights.length-1;
        /*So when do we have to stop this? Finding the container with the most water means we have to use a formula: area = width × height. Here width = r - l and for height we will take the minimum height because, over a minimum height, the water will spill down, which is of no use.
We will stop this looping condition when the two pointers meet. Instead of checking every pair, which we did in the brute force approach, we will check only the minimum number of pairs, like first and last. Then the pointers will move inward to find the container with the most water. When the two pointers meet, we can say that we checked all the two ends. We checked the entire array. For that we are going to use `while left < right`.*/
int best=0;
 while(l<r){
    int area=(r-l)*Math.min(heights[l],heights[r]);
    best=Math.max(best,area);
    // what we implemented in if else is "the shorter height has already did its part in contributing to the best so we throw it away and find better than it"
    if(heights[l]<=heights[r]) l++;
    else r--;
 }   
return best;
    }
}
