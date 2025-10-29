import java.io.*;
class Students
{
public static void main(String[] a) throws IOException
{
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
int n=50;
Integer.parseInt(br.readLine());
int m =20;
Integer.parseInt(br.readline());
System.out.println("Girls%=" +(m*100.0/n) +",Boys%=" +((n-m)*100.0/n));
}
}
