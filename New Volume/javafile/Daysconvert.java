import java.util.Scanner;
class Daysconvert
{
public static void main(String[]args)
{
Scanner sc = new
Scanner(System.in);
System.out.println("enter total days:");
int days = sc.nextint();
int years = days/365;
int months = (days % 365)/30;
int years = (days % 365) % 30;
System.out println("Years: " + years);
System.out.println("Months: " + months);
System.out.println("Days: " + remDays);
}
}