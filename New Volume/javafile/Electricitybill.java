public class Electricitybill
{
public static void main(String[] args)
{
String consumerName="Anjala Pradhan";
int consumerNumber="C12345";
String month="October";
int unitsconsumed=250;
double billAmount;
if(unitsconsumed<=100)
{
totalbill=unitsconsumed * 4.80;
}
else if(unitsconsumed<=300)
{
totalbill=(100*4.80) + ((unitsconsumed - 100) * 5.30);
}
else if (unitsconsumed<=500)
{
totalbill=(100 * 4.80) +(200 * 5.30) + ((unitsconsumed - 300) * 6.80);
}
else
{
totalbill=(100 * 4.80) + (200 * 5.30) + (200 *6.80) + ((unitsconsumed - 500 ) * 7.50);
}
return totalbill;
}
public static void displaybill(String name,String number,String month,int units,double amount)
{
System.out.println("---electricity bill details---");
System.out.println("consumer name:" + name);
System.out.println("consumer number:" + number);
System.out.println("Month:" + month);
System.out.println("Units consumed: " + units);
System.out.println("Total bill amount: %.2f%n",amount );
System.out.println("-------------------------" );
}
}






