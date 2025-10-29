public class Automorphic
{
public static void main(String[]args)
{
int n=25;
int sq=n*n;
int mod=1,temp=n;
while(temp>0)
{
mod*=10;
temp=temp/10;
}
if(sq%mod==n)
{
System.out.println("Automorphic");
}
else
{
System.out.println("not automorphic");
}
}
}
