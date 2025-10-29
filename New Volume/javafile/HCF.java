public class HCF
{
public static void main(String[]args)
{
int a = 10 ;
int b =20;
int max;
int HCF;
if(a>b)
max = a;
else
max = b;
while(true)
{
if(max%a ==0 && max%b ==0)
{
HCF=max;
break;
}
max=max + 1;
}
System.out.println(HCF);
}
}



