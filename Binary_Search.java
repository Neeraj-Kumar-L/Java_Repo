import java.util.Scanner;
public class Binary_Search
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int i,mid,p=0,lb=0,ub=4;
        int ar[]=new int[5];
        System.out.println("Enter in ascending order");
        for(i=0;i<5;i++)
        {
            ar[i]=sc.nextInt();
        }
        System.out.println("Enter the number to be searched");
           int n=sc.nextInt();
           while(lb<=ub)
           {
               mid=(lb+ub)/2;
               if(ar[mid]==n)
               {
                   p++;
                   break;
                }
                else if(ar[mid]>n)
                {
                    ub=mid-1;
                }
                else
                {
                    lb=mid+1;
                }
            }
            if(p==1)
            {
                System.out.println("The number is present at position no: "+(p+1));
            }
            else
            {
                 System.out.println("The number is not present");
                }
            }
        }
