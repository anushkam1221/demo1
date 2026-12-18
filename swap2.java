class swap2
{
    public static void main(String args [])
    {
        int x,y;
        x=10;
        y=20;
        x=x+y;
        y=x-y;
        x=x-y;
        System.out.println("X =" + x);
        System.out.println("Y =" + y);
    }
}