class Solution {
    public void reverse(int[] nums,int st,int end){
        int i=st;
        int j=end;
        while(i<j){
            int x=nums[i];
            nums[i]=nums[j];
            nums[j]=x;

            i++;
            j--;
        }
    }
    public void nextPermutation(int[] nums) {
        int pivot=-1;
        for(int i=nums.length-1;i>0;i--){
            if(nums[i-1]<nums[i]){
                pivot=i-1;
                break;
            }
        }
        int st=-1;
        if(pivot==-1){
            reverse(nums,0,nums.length-1);
        }
        else{
            for(int i=nums.length-1;i>=0;i--){
                if(nums[i]>nums[pivot]){
                    int x=nums[i];
                    nums[i]=nums[pivot];
                    nums[pivot]=x;
                    st=i;
                    break;
                }
            }
            reverse(nums,pivot+1,nums.length-1);
        }
    }
}