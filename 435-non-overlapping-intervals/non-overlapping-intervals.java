class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int cnt=0;
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->Integer.compare(a[1],b[1]));
        
        for(int[] inter:intervals){
            pq.offer(inter);
        }
        int prev=pq.poll()[1];
        for(int i=0;i<intervals.length-1;i++){
            int[] cur=pq.poll();
            int s=cur[0];
            int e=cur[1];

            if(s<prev){
                cnt++;
            }else{
                prev=e;
            }
        }
        return cnt;
    }
}