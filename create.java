package TwoDArray;
import java.util.Scanner;
public class create {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("enter the length of  row:");
        int r= sc.nextInt();
        System.out.print("enter the length of column");
        int c= sc.nextInt();
        int[][] ar =new int[r][c];
        System.out.println("enter the element: ");
        for(int i=0; i<r;i++)
        {
            for(int j=0;j<c;j++)
            {
                ar[i][j]=sc.nextInt();
            }
        }
        for(int i=0; i<r;i++)
        {
            for(int j=0;j<c;j++)
            {
                System.out.print(ar[i][j]+" ");
            }
            System.out.println();
        }
    }
    
}
