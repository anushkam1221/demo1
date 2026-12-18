import java.util.Scanner;
class sumofnatural
{
    public static void main(String args [])
    {
        int n,sum ;
        System.out.println("enter a number");
        Scanner obj = new Scanner (System.in);
        n = obj.nextInt();
        sum = n*(n+1)/2 ;
        System.out.println("sum of natural numbers = " + sum);
    }
}