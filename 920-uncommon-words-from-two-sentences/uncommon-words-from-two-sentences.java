class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        String[] arr = s1.split(" ");
        String[] brr = s2.split(" ");
        HashMap<String,Integer> map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            if(map.containsKey(arr[i])){
                map.put(arr[i],map.get(arr[i])+1);
            }
            else{
                map.put(arr[i],1);
            }
        }
        for(int i=0;i<brr.length;i++){
            if(map.containsKey(brr[i])){
                map.put(brr[i],map.get(brr[i])+1);
            }
            else{
                map.put(brr[i],1);
            }
        }
        List<String> list=new ArrayList<>();
        for(String key:map.keySet()){
            if(map.get(key)==1){
                list.add(key);
            }
        }
        String[] ans=new String[list.size()];
        for(int i=0;i<ans.length;i++){
            ans[i]=list.get(i);
        }
        return ans;

    }
}