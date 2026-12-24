class Solution {
    public int longestConsecutive(int[] nums) {

        Set<Integer> unums = new HashSet<>();
        int c = 0;
        int fc = 0;
        int i  = 1;

        for (int j = 0 ; j < nums.length ; j++)
            unums.add(nums[j]);
        
        for (Integer n : unums){
            if (!unums.contains(n - 1)){
                System.out.println("sequence starting : " + n);
                c++;
                while (unums.contains(n + i)){
                    c++;
                    i++;
                }

                fc = fc >= c ? fc : c;
                c = 0;
                i = 1;
            }

        }
        
        
        return fc;
            
    }
}
