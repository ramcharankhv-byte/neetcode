class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
       List<List<Integer>> results = new ArrayList<>();
       Set<List<Integer>> uniqueResults = new HashSet<>();
       for(int i=0; i<nums.length-1; i++)
       {
        int left = i+1;
        int right = nums.length-1;
        while(left<right)
        {
            int sum = nums[i]+nums[left]+nums[right];
            if(sum>0) right--;
            else if(sum<0) left++;
            else 
            {
                List<Integer> result = new ArrayList<>();
                result.add(nums[i]);
                result.add(nums[left]);
                result.add(nums[right]);
                uniqueResults.add(result);

                left++;
                right--;
            }
            
        }
       }
       for(List<Integer> result :uniqueResults)
       {
        results.add(result);
       }
       return results;
    }
}
