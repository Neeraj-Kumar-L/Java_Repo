import java.util.Scanner;
public class perfect_no
{
    public static void main(String []args)
    {
        Scanner sc=new Scanner(System.in );
        System.out.println("ENTER THE NUMBER");
        int n,i,s=0,dup;
        n=sc.nextInt();
        dup=n;
        for(i=1;i<=(n/2);i++)
        {
           if((n%i)==0)
           {
               s=s+i;
           }
        }
        if(s==dup)
            {
                System.out.println("PERFECT NUMBER");
            }
            else
            {
                System.out.println("NOT A PERFERCT NUMBER");
            }
            sc.close();
            
        }
    }