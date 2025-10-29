class Pattern40
{
public static void main(String[]args)
{
int[] arr={100,200,600,400,300,600};
int n=arr.length;
int large=-1;
int secondlarge=-1;
int thirdlarge=-1;
for(int i=n-1;i>=0;i--)
{
System.out.println(arr[i] +"");
if(arr[i]>large)
{
thirdlarge=secondlarge;
secondlarge=large;
large=arr[i];
}
else if(arr[i]>secondlarge && arr[i]!=large && arr[i]!=thirdlarge)
{
thirdlarge=secondlarge;
secondlarge=arr[i];
}
else if(arr[i]>thirdlarge && arr[i]!=large && arr[i]!=secondlarge)
{
thirdlarge=arr[i];
}
System.out.println(thirdlarge);
}
}
}