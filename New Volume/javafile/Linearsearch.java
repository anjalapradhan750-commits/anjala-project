class Linearsearch
{
public static void main(String[]args)
{
int[]arr={1,2,3,4,5,};
int search=3;
Boolean found = false;
for(int num:arr)
{
if(num==search)
{
found=true;
break;
}
}
if(found)
System.out.println(search +"found");
else
System.out.println(search + " not found");
}
}