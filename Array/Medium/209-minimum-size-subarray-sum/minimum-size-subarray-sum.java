class Solution {
    public int minSubArrayLen(int target, int[] nums) {
       int l = 0,best=Integer.MAX_VALUE;
       long sum=0;
       for(int r=0;r<nums.length;r++)
       {
          sum+=nums[r];             
          while(sum>=target){
            best = Math.min(r-l+1,best);
            sum-=nums[l++];
          }
       }
       if(best==Integer.MAX_VALUE) return 0;
       return best;
}
}
