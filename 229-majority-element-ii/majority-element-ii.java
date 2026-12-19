class Solution {
    public List<Integer> majorityElement(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        HashSet<Integer> set =new HashSet<>();
        List<Integer> list=new ArrayList<>();
        if(nums.length<3){
            for(int i=0;i<nums.length;i++){
                set.add(nums[i]);
            }
            for(int x:set){
                list.add(x);
            }
            return list;
        }
        
        for(int i=0;i<nums.length;i++){
            if(map.containsKey(nums[i])){
                int n=map.get(nums[i]);
                if(n>=nums.length/3){
                    set.add(nums[i]);
                }
                map.put(nums[i],map.get(nums[i])+1);
            }
            else{
                map.put(nums[i],1);
            }
        }
        for(int x:set){
                list.add(x);
            }
        return list;
    }
}