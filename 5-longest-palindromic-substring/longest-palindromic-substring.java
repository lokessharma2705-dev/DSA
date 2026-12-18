class Solution {
    public boolean check(String s){
        if(s.length()==1){
            return true;
        }
       int i=0;
       int j=s.length()-1;
       while(i<j){
        if(s.charAt(i)==s.charAt(j)){
            i++;
            j--;
        }
        else{
            return false;
        }
       }
       return true;
    }
    public String longestPalindrome(String s) {
        int maxlength=0,length=0;
        int sp=-1;
        for(int i=0;i<s.length();i++){
            for(int j=i;j<s.length();j++){
                boolean x=check(s.substring(i,j+1));
                if(x==true){
                    length=j-i+1;
                    if(length>maxlength){
                        maxlength=length;
                        sp=i;
                    }
                }
            }
        }
        return s.substring(sp,sp+maxlength);
    }
}