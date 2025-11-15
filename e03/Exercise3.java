public class Exercise3 {
    public static void main(String[] args) {
        int[][] a={{1,2,3,4},{5,6,7,8},{9,1,2,3},{4,5,6,7}};
        int s=0;for(int i=0;i<4;i++)s+=a[i][i];
        System.out.println("The sum of the main diagonal is: "+s);
    }
}