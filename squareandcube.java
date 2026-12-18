import java.util.*;
class squareandcube
{
    public static void main(String args [])
    {
        int a,b,square,cube;
        System.out.println("enter a,b");
        Scanner obj = new Scanner(System.in);
        a = obj.nextInt();
        b = obj.nextInt();
        square = a*a ;
        cube = b*b*b ;
        System.out.println("square is =" + square);
        System.out.println("cube is = " + cube); 

    }
}