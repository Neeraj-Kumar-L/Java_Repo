import java.util.*;
public class Bubble_Sort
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
        for(i=0;i<5;i++)
        {
            for(j=0;j<5-i-1;j++)
            {
                if(a[j]>a[j+1])
                {
                temp=a[j];
                a[j]=a[j+1];
                a[j+1]=temp;
            }
        }
    }
    System.out.println("SORTED ARRAY IS:");
    for(i=0;i<5;i++)
        {
            System.out.println(a[i]);
        }
    }
}