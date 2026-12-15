package Graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {

    int n,m;
    int[] dx={1,-1,0,0};
    int[] dy={0,0,1,-1};

    void dfs(int x,int y,int[] curFarmland,int[][] land){
        if(x<0 || y<0 || x>=n || y>=m || land[x][y]!=1){
            return;
        }
        land[x][y]=0;
        curFarmland[0]=Math.min(curFarmland[0],x);
        curFarmland[1]=Math.min(curFarmland[1],y);
        curFarmland[2]=Math.max(curFarmland[2],x);
        curFarmland[3]=Math.max(curFarmland[3],y);
        for(int i=0;i<4;++i){
            int curX=x+dx[i];
            int curY=y+dy[i];
            dfs(curX,curY,curFarmland,land);
        }
    }

    public int[][] findFarmland(int[][] land) {
        n=land.length;
        m=land[0].length;
        List<int[]> res = new ArrayList<>();
        for(int i=0;i<n;++i){
            for(int j=0;j<m;++j){
                if(land[i][j]==1){
                    int[] curFarmland={i,j,i,j};
                    dfs(i,j,curFarmland,land);
                    res.add(curFarmland);
                }
            }
        }
        return res.toArray(new int[res.size()][]);
    }
}
