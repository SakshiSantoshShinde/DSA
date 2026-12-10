class Solution {
    public int[] productExceptSelf(int[] nums) {
        /*int mul=1;
        int arr[]=new int[nums.length];
        for(int i=0;i<nums.length;i++)
        {
            for(int j=0;j<nums.length;j++)
            {
                if(j==i)
                {
                    continue;
                }
                mul=mul*nums[j];
                arr[i]=mul;
            }
            mul=1;
        }
        return arr;
        */
        int res[]=new int[nums.length];
        int prefix=1;
        int suffix=1;
        for(int i=0;i<nums.length;i++)
        {
            res[i]=prefix;
            prefix=prefix*nums[i];
        }
        for(int j=nums.length-1;j>=0;j--)
        {
            res[j]=res[j]*suffix;
            suffix=suffix*nums[j];
        }
        return res;
    }
}