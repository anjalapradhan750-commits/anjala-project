public class Automorphicrange
{
public static void main(String[]args)
{
for(int n=1;n<=1000;n++)    
{
int sq=n*n;
int mod=1,temp=n;
while(temp>0)
{
mod*=10;
temp=temp/10;
}
if(sq%mod==n)
{
System.out.println(n);
}
}
}
}
