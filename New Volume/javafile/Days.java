import java.io.*; 
class Days
{
public static void main(String[] a)throws IOException
{
int d =Integer.parseInt(new BufferedReader(new InputStreamReader(System.in)).readLine());
System.out.println("years=" + d/365 + ",months="+(d % 365)/30 +",days=" + (d%365)% 30);
}
}
