class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Step 1: Calculate frequency
        for (int num:nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Step 2: Unique elements
        List<Integer>ls=new ArrayList<>(map.keySet());

        // Step 3: Sort by frequency (descending)
        ls.sort((a, b)->map.get(b)-map.get(a));

        // Step 4: Get top K elements
        int[] arr=new int[k];

        for (int i=0;i<k;i++) {
            arr[i]=ls.get(i);
        }
        return arr;
    }
}