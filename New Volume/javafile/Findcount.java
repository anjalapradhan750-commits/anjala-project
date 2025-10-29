class Findcount
{
public static void main(String[]args)
{
int[] arr={5,6,7,5,10,11,5,5,9,6,2};
int n=arr.length;
int count=arr[0];
for(int i=0;i<=n;i++)
{
if(arr[i]<count)
{
count=arr[i+1];
}
}
System.out.println(count);
}
}
