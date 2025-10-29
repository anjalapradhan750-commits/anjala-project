public class LCM
{
public static void main(String[]args)
{
int a = 10 ;
int b =20;
int max;
int LCM;
if(a>b)
max = a;
else
max = b;
while(true)
{
if(max%a ==0 && max%b ==0)
{
LCM=max;
break;
}
max=max + 1;
}
System.out.println(LCM);
}
}



