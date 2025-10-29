public class Num
{
public static void main(String[]args)
{
int N =20;
for(int n=2;n<=N;n++)
{
int c=0;
for(int i=2;i<=n/2;i++)
if(n%i==0)
c=1;
if(c==0)
System.out.println(n+ " ");
}
}
}