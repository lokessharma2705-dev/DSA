class Solution {
    public boolean check(int n){
        while(n!=0){
            int r=n%10;
            if(r==0){
                return false;
            }
            n=n/10;
        }
        return true;
    }
    public int[] getNoZeroIntegers(int n) {
        int[] arr=new int[2];
        if(n==2){
            arr[0]=1;
            arr[1]=1;
        }
        int i=1;
        int j=n-1;
        while(i<j){
            boolean a=check(i);
            boolean b=check(j);
            if(a&&b){
                arr[0]=i;
                arr[1]=j;
            }
            i++;
            j--;
        }
        return arr;
    }
}