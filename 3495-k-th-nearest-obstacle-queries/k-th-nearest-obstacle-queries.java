class Solution {
    public int[] resultsArray(int[][] queries, int k) {
        PriorityQueue<Integer>pq=new PriorityQueue(Collections.reverseOrder());
        int n=queries.length;
        int[] ans=new int[n];

        for(int i=0;i<n;i++){
            int x=queries[i][0];
            int y=queries[i][1];
            int Dist=Math.abs(x)+Math.abs(y);

            pq.add(Dist);
            if(pq.size()>k){
                pq.poll();
            }
            if(pq.size()<k){
                ans[i]=-1;
            }else{
                ans[i]=pq.peek();
            }
        }
        return ans;

    }
}