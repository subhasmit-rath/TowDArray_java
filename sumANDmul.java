package TwoDArray;
import java.util.Scanner;
public class sumANDmul {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("enter the length of row:");
        int r= sc.nextInt();
        System.out.print("enter the length of coumln:");
        int c= sc.nextInt();
        int sum=0;
        int mul=1;
        int[][]ar=new int[r][c];
        System.out.print("enter the element:");
        for(int i=0; i<r;i++)
        {
            for(int j=0;j<c;j++)
            {
               ar[i][j]=sc.nextInt();
                System.out.print(ar[i][j]+" ");
               if(ar[i][j]%2==0)
               {
                sum+=ar[i][j];
               }
               else{
                mul*=ar[i][j];
               }
            }
            
          System.out.println();
        }
        System.out.println("the sum is:"+sum+"\nthe multiplication is:"+mul);
    }
    
}
