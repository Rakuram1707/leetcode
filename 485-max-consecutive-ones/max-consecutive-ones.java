class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max=0;
        int cur=1;
        int s=0;
        for(int i=0;i<nums.length;i++)
        {
           
            s=s+nums[i];
            if(s==cur)
            {
                max=Math.max(max,cur);
                cur++;
            }
            else
            {
                cur=1;
                s=0;
            }

        }
        return max;
        
    }
}