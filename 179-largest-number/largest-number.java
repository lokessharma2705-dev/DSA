class Solution {
    public String largestNumber(int[] nums) {
        for(int j=0;j<nums.length-1;j++){
            for(int i=0;i+1<nums.length;i++){
                int a=nums[i];
                int b=nums[i+1];
             String x= String.valueOf(a) + String.valueOf(b);
             String y= String.valueOf(b) + String.valueOf(a);
                if(x.compareTo(y)<0){
                   int c=nums[i];
                   nums[i]=nums[i+1];
                   nums[i+1]=c;
                }
            }
        }
        String ans="";
        int count=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                count++;
            }
            ans=ans+String.valueOf(nums[i]);
        }
        if(count==nums.length){
            return "0";
        }
        return ans;
    }
}