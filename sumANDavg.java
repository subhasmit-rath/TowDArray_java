package TwoDArray;
import java.util.Scanner;
public class sumANDavg {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("enter the element in row:");
        int r= sc.nextInt();
        System.out.print("enter the element in column");
        int c= sc.nextInt();
        int sum=0;
        int[][]ar= new int[r][c];
        System.out.print("enter the length of element:");
        for(int i=0; i<r;i++)
        {
            for(int j=0;j<c;j++)
            {
                ar[i][j]=sc.nextInt();
              sum+=ar[i][j];
            }
        }
        double avg= (double)sum/r*c;
        for(int i=0; i<r;i++)
        {
            for(int j=0;j<c;j++)
            {
              System.out.print(ar[i][j]+" ");
            }
            System.out.println();
        }
           System.out.println("the sum is:"+sum+"\nthe avarage is:"+avg);
        
    }
    
}
