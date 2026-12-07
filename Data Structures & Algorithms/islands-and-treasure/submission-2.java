class Solution {
    public void islandsAndTreasure(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        ArrayList<Integer> list = new ArrayList<>();

        int count = 0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j] == 0){
                    q.add(new int[]{i,j});
                }
            }
        }
        int[] next = {-1,1,0,0};
        int[] prev = {0,0,1,-1};
        while(!q.isEmpty()){
            int[] curr = q.poll();
            int p = curr[0];
            int col = curr[1];
            for(int j =0;j<4;j++){
                int r = p + next[j];
                int s = col + prev[j];
                if(r >=0 && s >=0 && r < n && s < m && grid[r][s] == Integer.MAX_VALUE){
                    grid[r][s] = grid[p][col] +1;
                    q.add(new int[]{r,s});

                }  
            }
        }
    }
}
