class Pattern25
{
public static void main(String[]args)
{
int arr1[]={1,2,3,4,5};
int n=arr1.length;
int[]arr2=new int[n];
int j=0;
for(int i=0;i<=n;i++)
{
arr2[j]=arr1[i];
j++;
}
for(i=n-1;i>=0;i--)
{
System.out.println(arr2[j] +"");
}
}
}