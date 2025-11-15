public class Exercise8 {
    public static void main(String[] args) {
        String[][] b=new String[3][3];
        String[] v={"X","O"," "};
        for(int i=0;i<3;i++)for(int j=0;j<3;j++)b[i][j]=v[(int)(Math.random()*3)];
        for(int i=0;i<3;i++){for(int j=0;j<3;j++)System.out.print(b[i][j]);System.out.println();}
    }
}