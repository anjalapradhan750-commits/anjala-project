import java.util.Scanner;
public class Atm
{
public static void main(String[]args)
{
scanner sc=new scanner(System.in);
int balance=10000;
System.ot.println("1. withdraw\n2.deposite");
System.out.println("enter choice:");
int choice =sc.nextInt();
if(choice==1)
{
System.out.println("enter amount to withdraw:");
int w=sc.nextInt();
if(w<=balance)
[
balance -=w;
System.out.println("withdraw successful!Balance:" +balance);
}
else
{
System.out.println("Insufficient balance !");
}
}
else if(choice==2)
{
System.out.println("enter amount to deposit:");
int d = sc.nextInt();
balance+=d;
System.out.println("Deposit successful!Balance:" + balance);
}
else
{
System.out.println("invalid choice");
}
}
}

