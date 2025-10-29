class Divisiblecheck
{
public static void main(String[]args)
{
int num = 18;
if(num % 3==0)
{
if(num %6==0)
{
if(num%9==0)
System.out.println("Divisible by 3,6 and 9");
else
System.out.println("Divisible by 3 and 6");
}
else
System.out.println("Divisible by 3 only");
}
else
System.out.println("not divisible by 3,6,or 9");
}
}


