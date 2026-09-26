import java.util.*;
public class Even_Odd_Array
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 10 numbers");
        int i;
        int a[]=new int[10];
        for( i=0;i<10;i++)
        {
            a[i]=sc.nextInt();
        }
        for(i=0;i<10;i++)
        {
            System.out.println(a[i]+" ");
        }
        for(i=0;i<10;i++)
        {
            if(a[i]%2==0)
            {
                System.out.println("EVEN NUMBERS="+a[i]);
            }
            if(a[i]%2!=0)
            {
                System.out.println("ODD NUMBERS="+a[i]);
            }
        }
    }
}
        
        