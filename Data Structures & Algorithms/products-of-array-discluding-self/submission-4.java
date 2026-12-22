class Solution {
    public int[] productExceptSelf(int[] nums) {
        int [] prefix = new int [nums.length];
        int [] suffix = new int [nums.length];
        int [] arr    = new int [nums.length];
        int m = 1;

        for (int i =  0 ; i < nums.length; i++){
            if (i == 0 ){
                prefix[i] = m;
                m = nums[i];
            }
            else {
                prefix[i] = m;
                m *= nums[i];
            }
        }
        m = 1;

        for (int i = nums.length - 1 ; i >= 0 ; i--){
            if (i == nums.length - 1){
                suffix[i] = m;
                m = nums[i];
            }
            else{
                suffix[i] = m;
                m *= nums[i];
            }
        }

        for (int i = 0 ; i < arr.length ; i++)
            arr[i] = prefix[i] * suffix[i];

        return arr;

    }
}  
