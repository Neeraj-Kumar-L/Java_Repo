import java.util.*;
public class piglatin
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        String s,s1="",s2="";
        System.out.println("ENTER THE WORD");
        s=sc.next();
        int r=s.length();
        int i;
        char ch;
        s=s.toLowerCase();
        for(i=0;i<r;i++)
        {
            ch=s.charAt(i);
            if((ch=='a')||(ch=='e')||(ch=='i')||(ch=='o')||(ch=='u'))
            {
                s1=s.substring(i);
                break;
            }
        }
        s2=s1+s.substring(0,i);
         System.out.println(s2);
        }
    }