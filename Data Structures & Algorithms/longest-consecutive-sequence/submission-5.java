class Solution {
    public int longestConsecutive(int[] nums) {
        Arrays.sort(nums);
        int maxLength =0;
        int currentLength=1;
        System.out.println(Arrays.toString(nums));

        if(nums.length==1)
           return 1;
        for(int i=0; i<nums.length-1; i++)
        {
            if(nums[i]==nums[i+1])
               continue;
            else if(nums[i]+1==nums[i+1])
                currentLength++;
            maxLength=Math.max(maxLength,currentLength);
        }
        return maxLength;
    }
}
