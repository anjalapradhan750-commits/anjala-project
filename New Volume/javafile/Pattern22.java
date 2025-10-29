class Pattern22
{
public static void main(String[]args)
{
int[] arr={1,2,3,4,5};
int n=arr.length;
int sum=0;
System.out.println("Linear traversal");
for(int i=n-1;i>=0;i--)
{
System.out.println(arr[i] +"");
sum=sum+arr[i];
}
System.out.println("sum="+sum);
}
}