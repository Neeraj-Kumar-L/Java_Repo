//An Ushwa number is a four-digit integer where the sum of all its individual digits equals twice the sum of its first and last digits.
import java.util.*;
public class Ushwa
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n,r,f,l,s=0,sd=0;
        double c=0.0;
        System.out.println("Enter a 4 Digit Number");
        n=sc.nextInt();
        int dup=n;
        int dup1=n;
        while(dup>0)
        {
            r=dup%10;
            s=s+r;
            dup=dup/10;
        }
        r=0;
        int s1=0;
        while(dup1>0)
        {
            r=dup1%10;
            s1=s1+r;
            dup1=dup1/1000;
       }
        sd=2*s1;
       if(s==sd)
        {
            System.out.println("THE ENTERED NUMBER IS USHWA NUMBER");
        }
        else
        {
            System.out.println("THE ENTERED NUMBER IS NOT USHWA NUMBER");
        }
    }
}