class Solution {
    public int maxArea(int[] heights) {
        // i ->      <- j  and each time i need to caluculate the area width * height 
        // the the value is the height and the index is the bar 
        int maxArea = 0;
        int i = 0 ;
        int j = heights.length - 1;
        // we need to move pointers inward each other by passing the shorter bar cause it's just capping the area 
        // and we can't move the taller one cause it can only shrink the width 
        // we gonna save each area to comparate with the max 
        // moving the taller can never create more area cause even if we found a taller after the tallter it will alwayse be less area cause we use the minimium between the taller and shorter and we gonna only shrink the width 
        while (i < j){
            int currentArea = Math.min(heights[i],heights[j]) * (j - i);
            maxArea = maxArea > currentArea ? maxArea : currentArea;
            if (heights[i] > heights[j])
                j--;
            else
                i++;
        }   
       return maxArea;
    }
}
