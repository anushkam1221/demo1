import java.util.*;
class paise
{
    public static void main(String args[])
    {
        int r,p;
        System.out.println("enter rupees");
        Scanner obj = new Scanner(System.in);
        r = obj.nextInt();
        p = r*100 ;
        System.out.println("paise = " + p);

    }
}