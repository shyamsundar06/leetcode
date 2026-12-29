class Solution {
    public int[] getConcatenation(int[] nums) {
        int n=nums.length;
        int temp[]=new int[n*2];
        for(int i=0;i<nums.length;i++)
        {
            temp[i]=nums[i];
            temp[i+n]=nums[i];
        }
        return temp;
    }
}