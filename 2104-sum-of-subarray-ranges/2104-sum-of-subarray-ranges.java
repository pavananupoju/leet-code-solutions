class Solution {
    public long subArrayRanges(int[] nums) {
        long sum =0;
         for(int i=0;i<nums.length;i++) 
         { 
            long diff =0;
             int min = nums[i];
            int max = nums[i];

            for(int j =i;j<nums.length;j++) 
            {
                   min = Math.min(min, nums[j]);
                max = Math.max(max, nums[j]);
                diff = (long) max -min;
                sum+=diff;
            }
         }
         return sum;
    }
}