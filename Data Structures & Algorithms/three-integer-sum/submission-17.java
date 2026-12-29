class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        List<List<Integer>> arr = new ArrayList<>();

        Arrays.sort(nums);
        // i need to use only one loop and not two 
        // we move to next i right after p1 reaches p2 so we will continue even after a match 
        // and we need to avoid duplicates for all the accountable indices i , p1 , p2 
        // and never compare p1 with i cause i has already it's own condition to check that 
        for (int i = 0 ; i < nums.length - 2 ; i++){
            if (i > 0 && nums[i] == nums[i -1])
                continue;
            int p1 = i + 1;
            int p2 = nums.length - 1;
            int target = -1 * nums[i];

            while (p1 < p2){
               
                if (nums[p1] + nums[p2] > target)
                    p2--;
                else if (nums[p1] + nums[p2] < target )
                    p1++;
                if (nums[p1] + nums[p2] + nums[i] == 0 && p1 < p2)
                {
                    if (nums[p1] == nums[p1 - 1] && p1 != 1 && p1 - 1 != i){
                        p1++;
                        continue;
                    }
                    if (p2 != nums.length - 1 && nums[p2] == nums[p2 + 1]){
                        p2--;
                        continue;
                    }
                    List<Integer> arr1 = new ArrayList<>();
                    arr1.add(nums[i]);
                    arr1.add(nums[p1]);
                    arr1.add(nums[p2]);
                    arr.add(arr1);
                    p1++;
                    p2--;
                }
                
            }
        }
        return arr;
    }
}
