public class Leap
{
public static void main(String[]args)
{
int y=2024;
if(y%400==0 || (y%4==0 && y%100!=0))
System.out.println(y+ " Leap year");
else
System.out.println(y+ "Not Leap year");
}
}