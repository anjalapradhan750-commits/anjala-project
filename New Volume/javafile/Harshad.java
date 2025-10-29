public class Harshad
{
public static void main(String[]args)
{
int n=18;
int sum=0;
int temp=n;
while(temp>0)
{
sum += temp%10;
temp=temp/10;
}
if(n%sum==0)
{
System.out.println("Harshad");
}
else
{
System.out.println("Not harshad");
}
}
}
