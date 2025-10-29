import java.util.Scanner;
class Employee
{
public static void main(String[]args)
{
Scanner sc = new
Scanner (System.in);
double salary = sc.nextDouble();
double pf = salary * 0.12;
double remaining =salary-pf;
double rent = remaining * 0.10,edu=remaining * 0.20;
System.out.println("provident fund = " + pf );
System.out.println("House rent = " + rent );
System.out.println("Education = " + edu );
}
}
