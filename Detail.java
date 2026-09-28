import java.util.*;
class Detail
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int i=0,k=-1;
        String name[]=new String[5];
        long phno[]=new long[5];
        System.out.println("Enter 5 names "); 
        for(i=0;i<5;i++)
        {                     
            name[i]=sc.next();
        }
        System.out.println("Enter 5 numbers "); 
        for(i=0;i<5;i++)
        {
            phno[i]=sc.nextLong();
        }
        String n;
        System.out.println("Enter the name to be searched");
        n=sc.next ();
        for(i=0;i<5;i++)
        {
            if(name[i].equalsIgnoreCase(n))
            {
                System.out.println("The phno is " +phno[i]);
                k=i;
                break;
            }
        }
            if(k==-1){
                System.out.println("no name ");
            }
             
    }
}