public class Year
{
public static void main(String[]args)
{
int year =2000;
Boolean isleap =false;
if((year % 4 ==0 && year % 100 !=0) || (year % 400 ==0))
{
Leap = true;
if( leap && year% 100==0)
{
System.out.println("year + " is a centurian leap year.");
}
else if(leap)
{
System.out.println("year + " is a leap year.");
}
else if(year %100 ==0)
{
System.out.println("year + "is  a century year but not aleap year.");
}
else
{
System.out.println( year + " is not a leap year.");
}
}
}