public class Exercise4 {
    public static void main(String[] args) {
        int[][] s={{70,80,90,85,75},{60,75,70,80,65},{90,95,85,80,88}};
        for(int i=0;i<s.length;i++){
            int sum=0;
            for(int j=0;j<5;j++)sum+=s[i][j];
            System.out.print("Student "+(i+1)+" scores: ");
            for(int j=0;j<5;j++){System.out.print(s[i][j]);if(j<4)System.out.print(", ");}
            System.out.println(" | Average: "+(sum/5));
        }
    }
}