import java.util.*;
public class divisible
{
    public static void main(String arg[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your number");
        int n=sc.nextInt();
        if(n%5==0)
        {
        System.out.println("The number is divisible by 5");
        }
        else
        {
            System.out.println("The number is not divisible by 5");
        }
    }
}