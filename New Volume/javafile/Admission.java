import java.util.Scanner;
public class Admission
{
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter your rank");
int rank=sc.nextInt();
if(rank>5000)
{
System.out.println("Admission in govt college");
}
else
{
System.out.println("Admission in private college");
}
}
}
