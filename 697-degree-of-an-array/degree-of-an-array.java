class Solution {
    public int findShortestSubArray(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        int max=Integer.MIN_VALUE;
        int ans=Integer.MAX_VALUE;
        int val=0;
        for(int key:map.keySet()){
            if(map.get(key)>max){
                max=map.get(key);
            }
        }
        for(int key:map.keySet()){
            if(map.get(key)==max){
                val=key;
                int p=0;
        while(nums[p]!=val){
            p++;
        }
        int q=nums.length-1;
        while(nums[q]!=val){
            q--;
        }
        ans=Math.min(ans,q-p+1);
            }
        }
        return ans;
    }
}