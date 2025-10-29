import java.util.Scanner;
public class Company
{
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter the price of mobile");
int price=sc.nextInt();
if(price>200000)
{
System.out.println("company:Samsung");
System.out.println("features:8GB RAM,128GB storage,5G");
}
else
{
System.out.println("company:Nokia");
System.out.println("features:4GB RAM,64GB storage,4G");
}
}
}




