public class Strongrange
{
public static void main(String[]args)
{
 for(int n=1;n<=1000;n++) 
 {
int num=n;
int temp=n ;
long sum=0;
while(temp>0)
{
int d=temp%10;
 long fact=1;
for(int i=1;i<=d;i++)
{
fact*=i;
}
sum+=fact;
temp=temp/10;
}
if(sum==n)
{
System.out.println(n);
}
}
}
}