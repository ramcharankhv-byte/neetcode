class Solution {
    public int[] topKFrequent(int[] nums, int k) {
       HashMap<Integer,Integer> freq = new HashMap<>();
        for(int num: nums)
           freq.put(num,freq.getOrDefault(num,0)+1);

        HashMap<Integer,List<Integer>> revMap = new HashMap<>();
        
        List<Integer> keys = new ArrayList<>(freq.keySet());

        for(int key : keys)
        {
            revMap.putIfAbsent(freq.get(key),new ArrayList<>());
            revMap.get(freq.get(key)).add(key);
        }

        List<Integer> frequencies = new ArrayList<>(revMap.keySet());

        Collections.sort(frequencies, Collections.reverseOrder());

        List<Integer> fullList = new ArrayList<>();
        for(int key : frequencies)
        {
           for(int val : revMap.get(key))
           {
             if(fullList.size()==k)
                break;

             fullList.add(val);
           }
        }

        int[] result = new int[fullList.size()];
        for (int i = 0; i < fullList.size(); i++) {
            result[i] = fullList.get(i);
        }
        return result;

    }
}
