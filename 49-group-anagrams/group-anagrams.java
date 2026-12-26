class Solution {
    public String help(String s){
        int[] arr=new int[26];
        for(int i=0;i<s.length();i++){
            int x=s.charAt(i)-'a';
            arr[x]++;
        }
        String ans="";
        for(int i=0;i<arr.length;i++){
            if(arr[i]>0){
                char ch=(char)(i+'a');
                ans=ans+ch+arr[i];
            }
        }
        return ans;
    }
    public List<List<String>> groupAnagrams(String[] str) {
        HashMap<String,List<String>> map=new HashMap<>();
        for(int i=0;i<str.length;i++){
            String s=help(str[i]);
            if(map.containsKey(s)){
                List<String> ans=map.get(s);
                ans.add(str[i]);
            }
            else{
                List<String> list = new ArrayList<>();
                list.add(str[i]);
                map.put(s,list);
            } 
        }
        List<List<String>> fin=new ArrayList<>();
        for(String x:map.keySet()){
            fin.add(map.get(x));
        }
        return fin;
        
    }
}