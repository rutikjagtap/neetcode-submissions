class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> adj = new ArrayList<>();
        for(int i=0;i<=n;i++){
            adj.add(new ArrayList<>());
        }
        int u =0;
        int v =0;
        int t =0;

        for(int[] p : times){
            u = p[0];
            v = p[1];
            t = p[2];
            adj.get(u).add(new int[]{v,t});
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->Integer.compare(a[1],b[1]));
        int[] dist = new int[n+1];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[k] = 0; 
        pq.offer(new int[]{k,0});
        while(!pq.isEmpty()){
            int[] curr = pq.poll();
            int node = curr[0];
            int distance = curr[1];
            if(distance > dist[node]){
                continue;
            }
            for(int[] next: adj.get(node)){
                int nextnode = next[0];
                int nextdistance = next[1];
                int ldistance = distance + nextdistance;
                if(dist[nextnode] > ldistance){
                    dist[nextnode] = ldistance;
                    pq.offer(new int[]{nextnode,ldistance});
                }
            }
        }
        int maxl = 0;
        for(int i=1;i<=n;i++){
            if(dist[i] == Integer.MAX_VALUE){
                return -1;
            }
            maxl = Math.max(dist[i],maxl);
        }
        return maxl;
    }
}
