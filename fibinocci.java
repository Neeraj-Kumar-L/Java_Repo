import java.util.Scanner;
public class fibinocci
{
    public static void main(String[]arg)
    {
        Scanner sc=new Scanner(System.in);
        int  a=0,b=1,s=0,i,n;
        System.out.println("ENTER THE LIMIT");
            n=sc.nextInt();
        System.out.print(a+" "+b);
        for(i=1;i<=n;i++)
        {
            s=a+b;
            System.out.print(" "+ s +" ");
            a=b;
            b=s;
           
        }
    }
}