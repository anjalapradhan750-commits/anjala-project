import java.util.Scanner;
public class Customerdemand
{
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter your custumer demand");
int qty=sc.nextInt();
if(qty>50)
{
System.out.println("Bulk order is discount applied");
}
else
{
System.out.println("Normal  order placed");
}
}
}