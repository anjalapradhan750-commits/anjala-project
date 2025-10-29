public class Fibonaccirange
{
public static void main(String[]args)
{
int a=0,b=1,sum=0,temp=0;sum=0;
System.out.println("fibonacci numbers between 1 to 1000");
while(b<=1000)
{
if(b>=1)
{
System.out.println(b + "");
}
int next = a+b;
a=b;
b=next;    
}
}
}