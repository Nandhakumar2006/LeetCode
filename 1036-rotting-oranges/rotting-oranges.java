class Pair{
    int row;
    int col;
    Pair(int i,int j){
        this.row=i;
        this.col=j;
    }
}
class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<Pair> q = new ArrayDeque<>();
        int[] drow = { -1,0,1,0};
        int[] dcol = { 0,1,0,-1};

        int m = grid.length;
        int n = grid[0].length;
        int[][] vis = new int[m][n];

        int count = 0 ;
        int iter = 0 ;

        for(int i = 0 ; i < m ; i++ ){
            for(int j = 0 ; j < n ; j++){
                if(grid[i][j]==2){
                    q.offer(new Pair(i,j));
                    vis[i][j]=1;
                }
                if(grid[i][j]==1) count++;
            }
        }
        if(count==0) return 0;

        while(!q.isEmpty()){
            int size = q.size();
            for(int i = 0 ; i < size ; i++ ){
                int r = q.peek().row;
                int c = q.peek().col;
                q.poll();
                for(int j = 0 ; j < 4 ; j++){
                    int nrow = r + drow[j];
                    int ncol = c + dcol[j];
                    if(nrow>=0 && nrow <=m-1&& ncol >=0 && ncol <=n-1 && vis[nrow][ncol]==0 && grid[nrow][ncol]==1){
                        q.offer(new Pair(nrow,ncol));
                        vis[nrow][ncol]=1;
                        count--;
                    }
                }
            }
            iter++;
        }

        if(count==0){
            return iter-1;
        }

        return -1;
        
    }
}