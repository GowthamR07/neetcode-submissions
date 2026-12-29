class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> dq=new ArrayDeque<>();
        int left=0;
        int[] result=new int[nums.length-k+1];
        int rin=0;
        for(int right=0;right<nums.length;right++){
        //1.if deque contains element array out of bound then remove it 
        while(!dq.isEmpty()&&dq.peek()==right-k){
            dq.poll();
        }
        //2.if dq peekLast element is smaller than current array element just remove it because we are implementing monotonic deque so we need to maintain the decreasing order i mean the first element will always be the max in the monotonic decreasing deque
        while(!dq.isEmpty()&&nums[dq.peekLast()]<nums[right]){
            dq.pollLast();
        }
        dq.offer(right);
        if(right>=k-1){
        result[rin]=nums[dq.peek()];
        rin++;
        }
        }
        return result;
    }
}
