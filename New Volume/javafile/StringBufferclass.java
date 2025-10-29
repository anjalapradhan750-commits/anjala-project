public class StringBufferclass {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Hello");

        sb.append(" world");
        System.out.println("After append: " + sb);

        // Example of a replace operation
        sb.replace(6, 11, "Java");
        System.out.println("After replace: " + sb);

        // Example of length and capacity
        System.out.println("Length: " + sb.length());
        System.out.println("Capacity: " + sb.capacity());
    }
}