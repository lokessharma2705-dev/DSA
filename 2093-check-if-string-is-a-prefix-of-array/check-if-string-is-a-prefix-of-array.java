class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String ans="";
        for(int i=0;i<words.length;i++){
            ans=ans+words[i];
            if(s.equals(ans)){
                return true;
            }
        }
        return false;
    }
}