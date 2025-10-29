public class Fibonacci
{
public static void main(String[]args)
{
int n =10;
int a=0,b=1,sum=0,temp=0;sum=0;
System.out.println(a+" " +b);
while(a<=n)
{
temp=a+b;
if(temp%2==0)
sum=sum+temp;
if(temp>=n)
break;
a=b;
b=temp;
temp ++;
System.out.println(" " +temp);
System.out.println(" " +sum);
}
}
}