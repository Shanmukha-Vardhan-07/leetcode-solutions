class Solution {
    public void dfs(int row,int col,int[][] ans,int[][] image,int newcolor,int[] delrow,int[] delcol,int inicolor){
        ans[row][col]=newcolor;
        int n=image.length;
        int m=image[0].length;

        for(int i=0;i<4;i++){
            int nrow=row+delrow[i];
            int ncol=col+delcol[i];

            if(nrow>=0 && nrow<n && ncol>=0 && ncol<m && image[nrow][ncol]==inicolor && ans[nrow][ncol]!=newcolor){
                dfs(nrow,ncol,ans,image,newcolor,delrow,delcol,inicolor);
            }
        }
    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int inicolor=image[sr][sc];
        int n=image.length;
        int m=image[0].length;

        int[][] ans=new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                ans[i][j]=image[i][j];
            }
        }
        int[] delrow={-1,0,1,0};
        int[] delcol={0,1,0,-1};

        dfs(sr,sc,ans,image,color,delrow,delcol,inicolor);

        return ans;
    }

}