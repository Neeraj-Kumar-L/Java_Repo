import java.util.*;
public class Twin
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        String s,fs="";
        System.out.println("ENTER THE SENTENCE");
        s=sc.nextLine();
        int r=s.length();
        int i,p=0;
        char ch1,ch2;
        s=s.toLowerCase();
        for(i=0;i<r-1;i++)
        {
            ch1=s.charAt(i);
            ch2=s.charAt(i+1);
            if((ch1==ch2))
            {
               p+=1;
            }
        }
        System.out.println(p+" TWIN LETTERS ARE PRESENT IN THIS SENTENCE" );
    }
}