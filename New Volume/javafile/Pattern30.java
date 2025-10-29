class Pattern30
{
public static void main(String[]args)
{
int[] arr={100,200,600,400,300,600};
int n=arr.length;
int large=-1;
int secondlarge=-1;
for(int i=n-1;i>=0;i--)
{
System.out.println(arr[i] +"");
if(arr[i]>large)
{
secondlarge=large;
large=arr[i];
}
else if(arr[i]>secondlarge && arr[i]!=large)
{
secondlarge=arr[i];
}
}
System.out.println(secondlarge);
}
}