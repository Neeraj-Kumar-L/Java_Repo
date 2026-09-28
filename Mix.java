import java.util.*;
import java.util.Scanner;

public class Mix
{
    String wrd;
    int len;
    public Mix()
    {
        wrd="";
        len=0;
    }
    
    public void feedword()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("ENTER THE WORD ");
        wrd=sc.next();
        wrd=wrd.toUpperCase();
    }
    void mix_word(Mix P,Mix Q)
    {
        int l1,l2,l,i;
        String big;
        String wrd1="";
        l1=P.wrd.length();
        l2=Q.wrd.length();
        if(l1<l2)
        {
            l=l1;
            big=Q.wrd;
        }
        else
        {
            l=l2;
            big=P.wrd;
        }
        for(i=0;i<l;l++)
        {
            wrd1=wrd1+P.wrd.charAt(i)+Q.wrd.charAt(i);
        }
        wrd1=wrd1+big.substring(i);
        len=wrd1.length();
    }
    void display()
    {
        System.out.println(wrd);
    }
    public static void main(String args[])
    {
        Mix M1=new Mix();
        Mix M2=new Mix();
        Mix M=new Mix();
        M1.feedword();
        M2.feedword();
        M.mix_word(M1,M2);
        M.display();
    }
}
