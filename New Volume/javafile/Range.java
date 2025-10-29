public class Range
{
public static void main(String[]args)
{
    int start=1;
    int end=30;
    for(int i=start;i<=end;i++)
    {
        int flag=0;
        for(int j=2;j<i;j++) 
        {    
            if(i%j==0)
            {
                flag=1;
                break;
            }
        }
        if(flag==0)
        {
            System.out.println(i);
}
}
}
}