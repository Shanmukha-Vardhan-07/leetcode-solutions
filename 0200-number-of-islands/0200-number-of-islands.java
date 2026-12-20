class Pair{
    int row;
    int col;
    Pair(int row,int col){
        this.row=row;
        this.col=col;
    }
}
class Solution {
    public int numIslands(char[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int cnt=0;
        boolean[][] vis=new boolean[n][m];

        for(int row=0;row<n;row++){
            for(int col=0;col<m;col++){
                if(!vis[row][col] && grid[row][col]=='1'){
                    cnt++;
                    bfs(row,col,vis,grid);
                }
            }
        }
        return cnt;


    }
    public void bfs(int ro,int co,boolean[][] vis,char[][] grid){
        vis[ro][co]=true;
        Queue<Pair> q=new LinkedList<>();
        q.add(new Pair(ro,co));
        int n=grid.length;
        int m=grid[0].length;

        while(!q.isEmpty()){
            int row=q.peek().row;
            int col=q.peek().col;

            q.poll();
            for(int delrow=-1;delrow<=1;delrow++){
                for(int delcol=-1;delcol<=1;delcol++){

                    if (Math.abs(delrow) + Math.abs(delcol) != 1)
                    continue;
                    
                    int nrow=row+delrow;
                    int ncol=col+delcol;


                    if(nrow>=0 && nrow<n && ncol>=0 && ncol<m && grid[nrow][ncol]=='1' && !vis[nrow][ncol]){
                        vis[nrow][ncol]=true;
                        q.add(new Pair(nrow,ncol));
                    }
                }
            }
        }
    }
}