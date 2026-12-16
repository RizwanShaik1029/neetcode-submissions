class Solution {
    public int maxArea(int[] heights) {
        int l = 0, r = heights.length-1,max=0;
        while(l<=r)
        {
            // area = height * width;
            int height = Math.min(heights[l],heights[r]);
            int width = r-l;
            int area  = height * width;
            max = Math.max(area,max);
            if(heights[l]<heights[r])
            {
                l++;
            }
            else{
                r--;
            }
        }

return max;
















        /*
        int l=0,r= heights.length-1;
        int max=0;
        while(l<r)
        {
            int hig = Math.min(heights[l],heights[r]);
            int len = r-l;
            int area = hig *len;
            max = Math.max(area,max);
            if(heights[l]<heights[r])
            {
                l++;
            }
            else{
                r--;
            }
        }
        return  max;
        */
    }
}
