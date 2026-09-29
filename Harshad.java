//A Harshad number (also called a Niven number) is an integer that can be cleanly divided by the sum of its own digits
import java.util.*;
import java.util.Scanner;
class Harshad
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n,r,s=0,dup;
        System.out.println("Enter the number");
        n=sc.nextInt();
        dup=n;
        while(n>0)
        {
            r=n%10;
            s=s+r;
            n=n/10;
        }
          if(dup%s==0)
          {System.out.println("harshad number");
            }
            else
            {
                System.out.println("not a harshad number");
            }
        }
    }