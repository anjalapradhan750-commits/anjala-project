public class Harshadrange
{
public static void main(String[]args)
{
for(int n=1;n<=1000;n++)
{
int sum=0;
int temp=n;
while(temp>0)
{
sum += temp%10;
temp=temp/10;
}
if(n%sum==0)
{
System.out.println(n);
}
}
}
}
