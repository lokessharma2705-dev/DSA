class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            if(map.containsKey(s.charAt(i))){
                map.put(s.charAt(i),map.get(s.charAt(i))+1);
            }
            else{
                map.put(s.charAt(i),1);
            }
        }
        List<Integer> list=new ArrayList<>();
        for(char x:map.keySet()){
            list.add(map.get(x));
        }
        Collections.sort(list);
        int ans=0;
        int diff=list.size()-k;
        for(int i=0;i<diff;i++){
            ans=ans+list.get(i);
        }
        return ans;
    }
}