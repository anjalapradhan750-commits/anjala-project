public class Neon
{
public static void main(String[]args)
{
int n=9;   
int sq=n*n;
int sum=0;
while(sq>0)
{
sum+=sq%10;
sq=sq/10;
}
if(sum==n)
{
System.out.println(n+"is neon ");
}
else
{
System.out.println(n + "not neon");
}
}
}