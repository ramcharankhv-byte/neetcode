class Solution {
    public int longestConsecutive(int[] nums) {

        if(nums.length ==0) return 0;
        Arrays.sort(nums);
        int maxLength =0;
        int currentLength=0;
        System.out.println(Arrays.toString(nums));
        for(int i=0; i<nums.length-1; i++)
        {
            if(nums[i]==nums[i+1])
               continue;
            else if(nums[i]+1==nums[i+1])
                currentLength++;
            else 
                currentLength=0;
            maxLength=Math.max(maxLength,currentLength);
        }
        return maxLength+1;
    }
}
