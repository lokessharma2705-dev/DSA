class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> list=new ArrayList<>();
        while(right>=left){
            int n=right;
            boolean ch=true;
            while(n!=0){
                int r=n%10;
                if(r==0||right%r!=0){
                    ch=false;
                }
                n=n/10;
            }
            if(ch==true){
                list.add(right);
            }
            right--;
        }
        Collections.reverse(list);
        return list;
    }
}