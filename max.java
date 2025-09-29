package TwoDArray;
//BY COULMN WISE 
import java.util.*;

public class max {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("enter the length of the row:");
        int r= sc.nextInt();
        System.out.print("enter the length of the column:");
        int c= sc.nextInt();
        int[][]ar=new int[r][c];
        System.out.print("enter the elemnt:");
        for(int i=0; i<c;i++)
        {
            int max=ar[i][0];
            for(int j=0;j<r;j++)
           {
            System.out.print(ar[j][i]+" ");
              if(ar[j][i]>max)
             {
                max=ar[j][i];
              } 
             }
              System.out.println();  
              System.out.println("the maximum number"+max);
            }
    }
    
}
