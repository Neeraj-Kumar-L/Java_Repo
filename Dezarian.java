import java.util.*;
public class Dezarian
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int c=0,n,r,x,m=0,s=0,dup,rev=0,p=0;
        System.out.println("ENTER THE NUMBER");
        n=sc.nextInt();
        dup=n;
        while(n>0)
        {
            c=c+1;
            r=n%10;
            
            x=(int)Math.pow(r,c);
            n=n/10;
            m=x;
        }
        x=0;
        p=p+m;
        if(p==dup)
        {
        System.out.println("DEZIRE NUMBER");
        }
        else
        {
            System.out.println("NOT A DEZIRE NUMBER");
        }
    }
}