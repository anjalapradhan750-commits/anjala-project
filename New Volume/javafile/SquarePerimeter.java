import java.util.Scanner;
class SquarePerimeter
{
public static void main(String[] args)
{ 
Scanner sc= new Scanner(System.in);
System.out.println("enter the diagonal:");
double d =sc.nextDouble();
double s =d/Math.sqrt(2);
double area =s*s;
double p =4*s;
System.out.println("side of the square:"+ s);
System.out.println("area of the square:"+ area);
System.out.println("perimeter of the square:"+ p);
}
}


