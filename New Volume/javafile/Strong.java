public class Strong
{
public static void main(String[]args)
{
int n=145,num=0,temp=0;
while(temp>0)
{
int d=temp%10;
fact=1;
for(int =i;i<=d;i++)
fact*=i;
sum+=fact;
temp=temp/10;
}
if(sum==n)
{
System.out.println("Strong number");
}
else
{
System.out.println("Not Strong");
}
}
}