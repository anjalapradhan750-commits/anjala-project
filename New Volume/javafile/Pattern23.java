class Pattern23
{
public static void main(String[]args)
{
int[] arr={10,20,30,40,50};
int n=arr.length;
int large=arr[0];
System.out.println("Linear traversal");
for(int i=n-1;i>=0;i--)
{
System.out.println(arr[i] +"");
if(large<arr[i+1])
{
large=arr[i+1];
}
System.out.println(large);
}
}
}