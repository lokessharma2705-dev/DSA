class Solution {
    public int removeDuplicates(int[] nums) {
        int count=0;
        int i=2;
        while(i<nums.length-count){
            if(nums[i]==nums[i-1]&&nums[i-1]==nums[i-2]){
                int j=i;
                while(j<nums.length-1){
                    nums[j]=nums[j+1];
                    j++;
                }
                count++;
            }
            else{
                i++;
            }
        }
        return nums.length-count;
    }
}