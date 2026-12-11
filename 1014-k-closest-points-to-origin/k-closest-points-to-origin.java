class Solution {
    public int[][] kClosest(int[][] points, int k) {
    PriorityQueue<int[]>pq=new PriorityQueue<>((a,b)->Integer.compare(distance(b),distance(a))) ;
    for(int i=0;i<points.length;i++) {
        pq.add(points[i]);
    
    if(pq.size()>k){
        pq.poll();
    }
    }
    int[][]ans=new int[k][2];

    for(int j=0;j<k;j++){
        ans[j]=pq.poll();
    }
    return ans;
    }
    private int distance(int[]p){
    return p[0]*p[0]+p[1]*p[1];
    }
}