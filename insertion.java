import java.util.Scanner;
public class insertion
{
    public static void main(String []args)
    {
        Scanner jn=new Scanner(System.in);
        int a[]=new int[50];
        System.out.println("ENTER 5 NUMBERS");
        int i,n=5;
        for(i=0;i<5;i++)
        {
            a[i]=jn.nextInt();
        }
         System.out.println("ENTER THE NUMBER THE NUMBER TO BE INSERTED");
         int num=jn.nextInt();
          System.out.println("ENTER IT'S POSITION ");
          int p=jn.nextInt();
          for(i=n-1;i>=p-1;i--)
          {
              a[i+1]=a[i];
              
        }
            a[p-1]=num;
            System.out.println("THE NEW INSERTED ARRAY IS");
            for(i=0;i<6;i++)
            {
             System.out.println(a[i]);
        }
      }
    }