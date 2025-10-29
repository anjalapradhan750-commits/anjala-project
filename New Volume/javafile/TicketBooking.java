class Booking implements Runnable
{
int available = 1; 
int passenger;
Booking(int p)
{
passenger = p;
}
public synchronized void run() 
{
String name = Thread.currentThread().getName();
if (available >= passenger)
{
System.out.println(name + " booked the seat successfully!");
available = available - passenger;
} 
else 
{
System.out.println("Sorry " + name + ", seat is not available!");
}
}
}
public class TicketBooking {
public static void main(String[] args) {
Booking booking = new Booking(1);  // Only 1 seat
Thread t1 = new Thread(booking);
Thread t2 = new Thread(booking);
t1.setName("Passenger 1");
t2.setName("Passenger 2");
t1.start();
t2.start();
}
}