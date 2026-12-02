class Solution {
    private boolean [][] visited;
    public int maxAreaOfIsland(int[][] grid) {
        int row=grid.length;
        int col=grid[0].length;
        visited=new boolean[row][col];
        int area=0;
        for(int r=0;r<row;r++)
        {
            for(int c=0;c<col;c++)
            {
                if(grid[r][c]==1&&!visited[r][c])
                {
                    area=Math.max(area,dfs(r,c,grid));
                }
            }
        }
        return area;
    }
    private int dfs(int r,int c,int [][] grid)
    {
        if(r<0||c<0||r>=grid.length||c>=grid[0].length||visited[r][c]||
        grid[r][c]==0)
        {
            return 0;
        }
        visited[r][c]=true;
        int res=1;
        res+=dfs(r+1,c,grid)+dfs(r-1,c,grid)+dfs(r,c-1,grid)+dfs(r,c+1,grid);
        return res;
    }
}
