public class Exercise5 {
    public static void main(String[] args) {
        int[][] m={{(int)(Math.random()*10),(int)(Math.random()*10),(int)(Math.random()*10)},
                   {(int)(Math.random()*10),(int)(Math.random()*10),(int)(Math.random()*10)},
                   {(int)(Math.random()*10),(int)(Math.random()*10),(int)(Math.random()*10)}};
        for(int[] r:m){for(int n:r)System.out.print(n+" ");System.out.println();}
        System.out.println();
        for(int j=0;j<3;j++){for(int i=0;i<3;i++)System.out.print(m[i][j]+" ");System.out.println();}
    }
}