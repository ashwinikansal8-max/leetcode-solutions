class Solution {
    public int longestSubarray(int[] nums) {
        int left=0,best=0,n=nums.length;

        int zeros=0;
        for(int right=0;right<n;right++){
            if(nums[right]==0) zeros++;
            while(zeros>1){
                if(nums[left++]==0) zeros--;
            }
            best=Math.max(best,right-left);
        }
        return best;
    }
}