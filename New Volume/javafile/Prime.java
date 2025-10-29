public class Prime
{
public static void main(String arg[])
{
int n=987,sum=0;
while(n>0)
{
int d= n%10;
if(d ==9 || d == 8 ||d ==7)
sum +=d;
n /=10;
}
System.out.println("sum of prime digits =" + sum);
}
}
