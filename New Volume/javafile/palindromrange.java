public class Palindromrange
{
public static void main(String[]args)
{
for(int n=1;n<=1000;n++)  
{
int sum=0;   
int rev=0;
int temp=n;
while(n>0)
{
rev=rev*10 + n%10;
n=n/10;
}
if(n==rev)
{
System.out.println(n);
}
}
}
}