class Solution {
    public int longestConsecutive(int[] nums) {

        if(nums.length ==0) return 0;
        Arrays.sort(nums);
        int maxLength =0;
        int currentLength=1;
        System.out.println(Arrays.toString(nums));
        for(int i=0; i<nums.length-1; i++)
        {
            if(nums[i]==nums[i+1])
            {
               maxLength=Math.max(maxLength,currentLength);
               continue;
            }
            else if(nums[i]+1==nums[i+1])
                currentLength++;
            maxLength=Math.max(maxLength,currentLength);
        }
        return Math.max(maxLength,currentLength);
    }
}
