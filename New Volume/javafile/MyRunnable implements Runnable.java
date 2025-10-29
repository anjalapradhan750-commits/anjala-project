class MyRunnable implements Runnable
{
public  void run()
{
for(int i=1;i<=4;i++)
{
System.out.println("Child thread:" +i);
}
}
}
public class B
{
public static void main (String[]args)
{
MyRunnable t1=new  MyRunnable();
Thread r=new Thread();
r.start();
for(int i=1;i<=4;i++)
{
System.out.println("Child thread:" +i);
}
System.out.println("Main thread is done");
}
}
