class NullpointerException
{
public static void main(String[]args)
{
try
{
String str=null;
System.out.println(str.toUpperCase());
}
catch(NullPointerException n)
{
System.out.println("we can not covert null into uppercase");
}
}
}