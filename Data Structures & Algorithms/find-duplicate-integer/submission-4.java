class Solution {
    public int findDuplicate(int[] nums) {
        int l=0;
        while(l<nums.length)
        {
            int r= nums[l]-1;
            if(nums[l]!=nums[r])
            {
                int temp= nums[l];
                nums[l]=nums[r];
                 nums[r]=temp; 
            }
            else{
                if(l!=r)
                {
                    return nums[l];
                }
                l++;
            }
        }
        for(int i=1;i<nums.length;i++)
        {
            if(nums[i]==nums[i-1])
            {
                return nums[i];
            }
            // else{}
        }
        return -1;
    }
}
