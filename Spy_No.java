//A Spy Number is a number where the sum of its individual digits is equal to the product of its digits.
import java.util.*;
public class Spy_No
{
    public static void main(String args[])
    {
        Scanner sc= new Scanner(System.in);
        int n,p=1,s=0,r;              
        System.out.println("Enter a number");
        n=sc.nextInt();
        while(n>0)
        {
            r=n%10;
            s=s+r;
            p=p*r;
            n=n/10;
        }
        if(s==p)
        {
            System.out.println("Spy Number");
        }
        else
        System.out.println("NoT a NUMBER sPY");
    }
}