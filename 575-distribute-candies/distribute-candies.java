class Solution {
    public int distributeCandies(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        int x=nums.length/2;
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
        if(x<set.size()){
            return x;
        }
        return set.size();
    }
}