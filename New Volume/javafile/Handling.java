public class Handling
{
public static void main(String[]args)
{
try
{
System.out.println("let's learn java");
int a=10,b=0,c;
c=a/b;
System.out.println(c);
System.out.println("Try block executed");
}
catch(ArithmeticException e)
{
System.out.println("can't / by 0");
}
try
{
int ar[]={10,20,30};
System.out.println(ar[5]);
}
catch(ArrayIndexOutBoundException f)
{
System.out.println("beyond the array limit");
}
