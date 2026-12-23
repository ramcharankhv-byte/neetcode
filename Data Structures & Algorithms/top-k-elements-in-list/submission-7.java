class Solution {
    public int[] topKFrequent(int[] nums, int k) {
       Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        Collection<Integer> values = freq.values();
        Map<Integer, List<Integer>> reverseMap = new HashMap<>();
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            int key = entry.getKey();
            int value = entry.getValue();
            reverseMap.computeIfAbsent(value, x -> new ArrayList<>()).add(key);
        }

        List<Integer> keys = new ArrayList<>(reverseMap.keySet());
       Collections.sort(keys, Collections.reverseOrder());
        

        List<Integer> fullList = new ArrayList<>();
        for (int key : keys) {
            for (int val : reverseMap.get(key)) {
                if (fullList.size() == k) {
                    return fullList.stream().mapToInt(Integer::intValue).toArray();
                }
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
