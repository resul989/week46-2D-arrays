public class Exercise2 {
    public static void main(String[] args) {
        int[][] a={{1,2,3},{4,5,6},{7,8,9}};
        for(int i=0;i<3;i++){int s=0;for(int j=0;j<3;j++)s+=a[i][j];System.out.println("Sum of row "+(i+1)+": "+s);}
        for(int j=0;j<3;j++){int s=0;for(int i=0;i<3;i++)s+=a[i][j];System.out.println("Sum of column "+(j+1)+": "+s);}
    }
}