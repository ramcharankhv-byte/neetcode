class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        List<Integer> result = new ArrayList<>();

        for(int num : nums)
            map.put(num, map.getOrDefault(num,0)+1);

        for(int key : map.keySet())
        {
           if(map.get(key)>=k)
            result.add(key);
        }

        System.out.println(map);

        return new int[] {};

          int[] arr = new int[result.size()];
          for (int i = 0; i < result.size(); i++) {
              arr[i] = result.get(i);
             }
          return arr;

    }
}
