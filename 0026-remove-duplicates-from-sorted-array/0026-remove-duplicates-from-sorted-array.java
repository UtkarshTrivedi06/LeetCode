class Solution {
    public int removeDuplicates(int[] nums) {
        int c=0;
        for(int i=1;i<nums.length;i++){
            if(nums[c]!=nums[i]){
                c++;
                int temp=nums[c];
                nums[c]=nums[i];
                nums[i]=temp;
            }
        }
        return c+1;
    }
}