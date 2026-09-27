import java.util.*;
public class Left_Diag
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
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
        System.out.println("Array Elements are:");
        for(i=0;i<3;i++)
        {
            for(j=0;j<3;j++)
            {
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("DIAGONAL ELEMENTS ARE:");
        for(i=0;i<3;i++)
        {
            for(j=0;j<3;j++)
            {
                if(a[i]==a[j])
                System.out.println(a[i][j]);
            }
        }
    }
}