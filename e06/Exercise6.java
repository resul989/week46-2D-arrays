public class Exercise6 {
    public static void main(String[] args) {
        int[][] a=new int[3][3];
        for(int i=0;i<3;i++)for(int j=0;j<3;j++)a[i][j]=(int)(Math.random()*10);
        for(int i=0;i<3;i++){
            int max=a[i][0];
            for(int j=0;j<3;j++)if(a[i][j]>max)max=a[i][j];
            System.out.println("Max in row "+(i+1)+": "+max);
        }
    }
}