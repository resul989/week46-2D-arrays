public class Exercise7 {
    public static void main(String[] args) {
        String[] d={"Mon","Tue","Wed","Thu","Fri","Sat","Sun"};
        double[][] t=new double[7][4];
        for(int i=0;i<7;i++)for(int j=0;j<4;j++)t[i][j]=Math.random()*30;
        for(int i=0;i<7;i++){
            double s=0;
            for(int j=0;j<4;j++)s+=t[i][j];
            System.out.println(d[i]+" average temperature: "+(s/4));
        }
    }
}