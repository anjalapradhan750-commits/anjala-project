import java.util.Scanner;
public class Taxi
{
public static void main(String arg[])
{
Scanner sc =new Scanner(System.in);
System.out.println("enter taxi number");
String taxiNo = sc.nextLine();
System.out.println("enter distance");
int d = sc.nextInt();
double amount;
if(d<=5) 
{
amount = 100;
System.out.println("Taxi Bill");
}
else if(d<=15) 
{
amount =100 + (d-5) *10;
System.out.println("Taxi no");
}
else if (d<= 25)
{
 amount =200 +(d- 15) * 8;
System.out.println("Distance");
}
else
{
amount = 280 + (d-25) *5;
System.out.println("Amount");
}
}
}