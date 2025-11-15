public class Exercise9 {
    public static void main(String[] args) {
        int[][] g={{0,1,0,0,1},{1,1,0,1,0},{0,1,0,0,0},{1,0,1,1,0},{0,0,0,1,1}};
        for(int k=0;k<6;k++){
            for(int i=0;i<5;i++){for(int j=0;j<5;j++)System.out.print(g[i][j]);System.out.println();}
            System.out.println();
            int[][] n=new int[5][5];
            for(int i=0;i<5;i++)for(int j=0;j<5;j++){
                int c=0;
                for(int x=-1;x<=1;x++)for(int y=-1;y<=1;y++){
                    if(x==0&&y==0)continue;
                    int r=i+x,c2=j+y;
                    if(r>=0&&r<5&&c2>=0&&c2<5)c+=g[r][c2];
                }
                if(g[i][j]==1)n[i][j]=(c==2||c==3)?1:0;
                else n[i][j]=(c==3)?1:0;
            }
            g=n;
        }
    }
}