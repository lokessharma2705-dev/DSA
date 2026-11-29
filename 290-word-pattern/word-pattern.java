class Solution {
    public boolean wordPattern(String pattern, String s) {
        HashMap<Character,String> map=new HashMap<>();
        HashMap<String,Character> map1=new HashMap<>();
        String []arr=s.split(" ");
        if(pattern.length()!=arr.length){
            return false;
        }
        boolean check1=true,check2=true;
        for(int i=0;i<arr.length;i++){
            char key=pattern.charAt(i);
            String value=arr[i];
            if(map.containsKey(key)){
                if(map.get(key).equals(arr[i])){
                    continue;
                }
                else{
                    check1=false;
                }
            }
            else{
                map.put(key,value);
            }
        }
        for(int i=0;i<arr.length;i++){
            String key=arr[i];
            char value=pattern.charAt(i);
            if(map1.containsKey(key)){
                if(map1.get(key)==pattern.charAt(i)){
                    continue;
                }
                else{
                    check2=false;
                }
            }
            else{
                map1.put(key,value);
            }
        }
        if(check1&&check2){
            return true;
        }
        else{
            return false;
        }
    }
}