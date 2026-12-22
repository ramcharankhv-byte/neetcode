class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(nums[0],0);
        for(int i =1; i<nums.length; i++)
        {
            int required = target - nums[i];
            // System.out.println(required);
            // System.out.println(map.containsKey(required));
            if(map.containsKey(required))
            {
                return new int[] {map.get(required),i};
            }
            map.put(nums[i],i);
        }
        return new int[]{};
    }
}
