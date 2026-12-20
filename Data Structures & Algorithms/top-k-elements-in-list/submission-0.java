class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> pairs = new HashMap<>();

        for (int i = 0 ; i  < nums.length ; i++)
            pairs.put(nums[i],pairs.getOrDefault(nums[i],0) + 1);

        List<int[]> arr = new ArrayList<>();

        for (Map.Entry<Integer,Integer> entry : pairs.entrySet())
                arr.add(new int[]{entry.getValue(),entry.getKey()});
        // | [3,1] | [2,2] | [1,3]
        arr.sort( (a,b) -> b[0] - a[0] );

        int [] res = new int[k];

        for (int i = 0; i < k ; i++){
            res[i] = arr.get(i)[1];
        }

        return res;
        
    }
}
