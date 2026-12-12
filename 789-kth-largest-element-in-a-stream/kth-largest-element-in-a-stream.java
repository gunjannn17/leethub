class KthLargest {
PriorityQueue<Integer>pq;
int limit;
public KthLargest(int k, int[] nums) {
limit=k;
pq=new PriorityQueue<>();
for(int i=0;i<nums.length;i++){
pq.add(nums[i]);
if(pq.size()>limit){
    pq.poll();
}

}
        
    }
    
    public int add(int val) {
      pq.add(val);
      if(pq.size()>limit){
        pq.poll();
      }
        return pq.peek();
    }
}

/**
 * Your KthLargest object will be instantiated and called as such:
 * KthLargest obj = new KthLargest(k, nums);
 * int param_1 = obj.add(val);
 */