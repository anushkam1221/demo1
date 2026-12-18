import java.util.*;
class sumofsquare
{
    public static void main(String args [])
    {
        int a,b,c,d,sum;
        System.out.println("enter a,b");
        Scanner obj = new Scanner(System.in);
        a = obj.nextInt();
        b = obj.nextInt();
        c = a*a ;
        d = b*b ;
        System.out.println("square of a = " + c);
        System.out.println("square of b = " + d);

        sum = c+d ;
        System.out.println("sum of squares = " + sum);
    }    
}