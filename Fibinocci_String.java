
import java.util.Scanner;
public class Fibinocci_String
{
    public static void main(String[]arg)
    {
        Scanner sc=new Scanner(System.in);
        int i;
        String a,b,s="";
        System.out.println("ENTER THE 2 WORDS");
        a=sc.next();
        b=sc.next();
        for(i=0;i<20;i++)
        {
            s=a+b;
            a=b;
            b=s;
            System.out.println( s );
        }
    }
}