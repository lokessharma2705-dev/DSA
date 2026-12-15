class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> dq=new ArrayDeque<>();
        List<Integer> list=new ArrayList<>();
        int arr[]=new int[nums.length-k+1];
        for(int i=0;i<k;i++){
          while(dq.size()>0&&nums[dq.getLast()]<=nums[i]){
            dq.removeLast();
          }
        dq.addLast(i);
        }
        for(int i=k;i<nums.length;i++){
            list.add(nums[dq.getFirst()]);
            while(dq.size()>0&&nums[dq.getLast()]<=nums[i]){
            dq.removeLast();
            }
            while(dq.size()>0&&dq.getFirst()<=i-k){
                dq.removeFirst();
            }
            dq.addLast(i);
        }
        list.add(nums[dq.getFirst()]);
        for(int i=0;i<list.size();i++){
            arr[i]=list.get(i);
        }
        return arr;
    }
}