public class MinMax
{
public static void main(String[]args)
{
int a=10;
int b=20;
int c=30;
int greatest =a;
if(b>greatest)
{
greatest=b;
}
if(c>greatest)
{
greatest=c;
}
int smallest=a;
if(b<smallest)
{
smallest=b;
}
if(c<smallest)
{
smallest=c;
}
System.out.println("the three numbers are :"+ a +" ,"+ b +","+ c );
System.out.println("greatest number:"+greatest);
System.out.println("smallest number:"+smallest);
}
}


