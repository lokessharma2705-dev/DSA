class Solution {
    public int secondHighest(String s) {
        int max=Integer.MIN_VALUE;
        int smax=-1;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                int x=(int)(ch-'0');
                if(x>max){
                    max=x;
                }
            }
        }
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                int x=(int)(ch-'0');
                if(x>smax&&x<max){
                    smax=x;
                }
            }
        }
        return smax;
    }
}