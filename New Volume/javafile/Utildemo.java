import java.util.*;
public class Utildemo
{
public static void main(String[]args)
{
ArrayList<String>list=new ArrayList<>();
list.add("Strawberry");
list.add("Grapes");
list.add("litchi");
list.add("Blackberry");
list.add("Papaya");
System.out.println(list);
System.out.println("First fruit"+ list.get(0));
list.remove("Grapes");
System.out.println("Remaining list of fruits:");
for(String lists:list)
{
System.out.println(lists);
}
}
}