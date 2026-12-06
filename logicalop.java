public class logicalop {
    public static void main(String args[])
    {
        //Logical Operators
        int a=10,b=5,c=10,d=20;
        System.out.println((a>b)&&(c>b));
        System.out.println((a>b)||(c>d));
        System.out.println(!(a>b));
        System.out.println((a>b)&&(d<a));
    }
}
