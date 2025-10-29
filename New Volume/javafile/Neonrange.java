public class Neonrange
{
public static void main(String[]args)
{
for(int n=1;n<=1000;n++)
{
int square=n*n;
int sum=0;
int temp=square;
while(temp>0)
{
sum+=temp%10;
temp=temp/10;
}
if(sum==n)
{
System.out.println(n+" ");
}
}
}
}