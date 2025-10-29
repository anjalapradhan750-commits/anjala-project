class Pattern28
{
public static void main(String[]args)
{
int[] arr={100,200,300,400,500};
int n=arr.length;
int left=0;
int right=n-1;
int temp;
while(left<right)
{
temp=arr[left];
arr[left]=arr[right];
arr[right]=temp;
left++;
right--;
}
for(int i=0;i<n;i++)
{
System.out.println(arr[i]);
}
}
}