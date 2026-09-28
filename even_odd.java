import java.util.*;
class even_odd
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 3 Number");
        int a=sc.nextInt();
        int b= sc.nextInt();
        int c= sc.nextInt();
        int even=0,odd=0;
        if(a%2==0)
        {
            even++;
        }
        else
        {
           odd++;
        }
        if(b%2==0)
        {
            even++;
        }
        else
        {
          odd++;
        }
        if(c%2==0)
        {
            even++;
        }
        else
        {
            odd++;
        }
         System.out.println("Even number="+even);
         System.out.println("Odd number="+odd);
        if((a>b)&&(a>c))
        {
            System.out.println(a+" Is the Largest ");
        }
         if((b>a)&&(b>c))
        {
            System.out.println(b+ " Is the largest");
        }
        if((c>a)&&(c>b))
        {
            System.out.println(c+" Is the Largest");
        }
    }
}