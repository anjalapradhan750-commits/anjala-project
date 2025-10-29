public class Pen
{
String type="gel";
String colour="red";
public void print()
{
Ststem.out.println("the type of the pen is:"+ this. type");
System.out.println("the colour of the pen is:"+ this. colour");
}
public static void main(String[]args)
{
pen p1=new pen();
p1.print();
pen p2=new pen();
p2.print();
}
}