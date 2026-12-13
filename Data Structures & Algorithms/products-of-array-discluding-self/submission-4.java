class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[]  a = new int[nums.length];
        a[0]=1;
        for(int i=0;i<nums.length-1;i++)
        {
            a[i+1] = a[i]*nums[i];

        }
        int n = nums[nums.length-1];
        for(int i=nums.length-2;i>=0;i--)
        {
           
            a[i] = a[i] * n;
            n = n *nums[i];
        }
    //     return a;
    // }}
        /*
        int[] ar = new int[nums.length];
        ar[0]=1;
        for(int i=1;i<nums.length;i++)
        {
            ar[i] = nums[i-1]*ar[i-1];
        }
        int suffix = 1;

        for(int i=nums.length-1;i>=0;i--)
        {
            ar[i] = ar[i] * suffix;
            suffix = suffix * nums[i];
        }

        /*
        int product = 1,count=0;
        boolean flag = false;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]!=0){
                product = product * nums[i];
            }
            else{
                flag = true;
                count++;
            }
        }
        for(int i=0;i<nums.length;i++)
        {
            if(flag==true)
            {
                if(count >1)
                {
                    return ar;
                }
                if(nums[i]!=0)
                {
                    ar[i]=0;
                }
                else{
                    ar[i]=product;
                }
            }
            else{
                ar[i]  = product/nums[i];
            }
        }
        */
        return a;
    }
}  
