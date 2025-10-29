public class Factorial
{
public Static void main(String[]args)
{
int num =5;
long fact =1;
for(int i=1;i<=num;i++)
{
fact = fact*i;
}
System.out.println("Factorial of " + num +"=" + fact);
}
}