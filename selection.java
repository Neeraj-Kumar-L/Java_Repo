import java.util.*;
public class selection
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int a[]=new int[5];
        System.out.println("ENTER THE ELEMENTS");
        int i;
        for(i=0;i<5;i++)
        {
            a[i]=sc.nextInt();
        }
        int j,p=0,temp;
        for(i=0;i<4;i++)
        {
            p=i;
            for(j=i+1;j<5;j++)
            {
                if(a[p]>a[j])
                {
                    p=j;
                }
            }
            if(p!=i)
            {
                temp=a[i];
                a[i]=a[p];
                a[p]=temp;
            }
        }
        System.out.println("SORTED ELEMENTS");
        for(i=0;i<5;i++)
        {
            System.out.print(a[i]+" ");
        }
    }
}