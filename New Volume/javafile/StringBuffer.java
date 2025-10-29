public class StringBuffer 
{
public static void main(String[] args) 
{
        
StringBuffer sb = new StringBuffer("Hello");
System.out.println("the current string is:" +sb);
        
        sb.append(" World");
        System.out.println("After append: " + sb);

        
        sb.insert(5, " Java");
        System.out.println("After insert: " + sb);

        
        sb.replace(6, 10, "Awesome");
        System.out.println("After replace: " + sb);

        
        sb.delete(6, 14);
        System.out.println("After delete: " + sb);

        
        sb.reverse();
        System.out.println("After reverse: " + sb);
    }
}