class Pattern24
{
public static void main(String[]args)
{
int[] arr={10,20,30,40,50};
int n=arr.length;
int small=arr[0];
for(int i=n-1;i>=0;i--)
{
if(arr[i]<small)
{
small=arr[i+1];
}
}
System.out.println(small);
}
}
