import java.util.*;
public class Transpose
{
    public static void main(String args[])
    {Scanner sc=new Scanner(System.in);
        int a[][]=new int[3][3];
        int i,j;
        System.out.println("ENTER THE ARRAY ELEMENTS");
        for(i=0;i<3;i++)
        {
            for(j=0;j<3;j++)
            {
                a[i][j]=sc.nextInt();
            }
        }
         for(i=0;i<3;i++)
        {
            for(j=0;j<3;j++)
            {
                System.out.print(a[i][j]+" ");
            }
             System.out.println();
        }
        System.out.println("TRANSPOSE ARE:");
        for(i=0;i<3;i++)
        {
            for(j=0;j<3;j++)
            {
                System.out.print(a[j][i]+" ");
            }
             System.out.println();
    }
}
}