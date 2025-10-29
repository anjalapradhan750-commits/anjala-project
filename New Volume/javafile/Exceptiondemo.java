class Exceptiondemo
{
public static void main(String[]args)
{
try
{
int a=10/0;
}
catch(ArithmeticException e)
{
System.out.println("Error:" +e);
}
System.out.println("Program continuous...");
}
}