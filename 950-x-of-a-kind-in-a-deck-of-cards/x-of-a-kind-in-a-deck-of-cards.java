class Solution {
    public static int gcd(int a, int b) {
    if (b == 0) {
        return Math.abs(a);
    }
    return gcd(b, a % b);
    }
    public boolean hasGroupsSizeX(int[] deck) {
        List<Integer> list=new ArrayList<>();
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<deck.length;i++){
            map.put(deck[i],map.getOrDefault(deck[i],0)+1);
        }
        for(int key : map.keySet()){
            int freq = map.get(key);
            list.add(freq);
        }
        int res=list.get(0);
        for(int i=1;i<list.size();i++){
            res=gcd(res,list.get(i));
        }
        if(res>1)
        return true;

        return false;
    }
}