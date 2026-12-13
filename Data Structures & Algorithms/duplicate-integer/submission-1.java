class Solution {
    public boolean hasDuplicate(int[] nums) {
        
        HashMap<Integer,Integer> concurrency = new HashMap();
        
        for(int i = 0 ; i < nums.length ; i++){
            if (concurrency.containsKey(nums[i]))
                    return true;
            else concurrency.put(nums[i],1);
        }
            return false;
    }
}