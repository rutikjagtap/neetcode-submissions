class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0;i < numCourses;i++){
            adj.add(new ArrayList<>());
        }
        int[] indegree = new int[numCourses];
        for(int[] p : prerequisites){
            int course = p[0];
            int prerequisite = p[1];

            adj.get(prerequisite).add(course);
            indegree[course]++;
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i < numCourses;i++){
            if(indegree[i] == 0){
                q.add(i);
            }
        }
        int[] ans = new int[numCourses];
        int count = 0;
        while(!q.isEmpty()){
            int node = q.poll();
            ans[count++] = node;
            for(int next : adj.get(node)){
                indegree[next]--;
                if(indegree[next] == 0){
                    q.add(next);
                }
            }
        }
        if(count != numCourses){
            return new int[0];
        }
        return ans;
    }
}
