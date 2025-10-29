public class StringMethodExample {
    public static void main(String[] args) {
        String str1 = "Hello World";
        String str2 = " Java Programming";

        // 1. Length of a string
        System.out.println("Length of str1: " + str1.length());

        // 2. Convert to uppercase
        System.out.println("Uppercase: " + str1.toUpperCase());

        // 3. Convert to lowercase
        System.out.println("Lowercase: " + str1.toLowerCase());

        // 4. Concatenate strings
        String str3 = str1.concat(str2);
        System.out.println("Concatenated string: " + str3);

        // 5. Check if string contains a substring
        System.out.println("Contains 'World'? " + str1.contains("World"));

        // 6. Compare two strings
        System.out.println("str1 equals str2? " + str1.equals(str2));

        // 7. Compare ignoring case
        System.out.println("str1 equalsIgnoreCase 'hello world'? " + str1.equalsIgnoreCase("hello world"));

        // 8. Character at specific index
        System.out.println("Character at index 4: " + str1.charAt(4));

        // 9. Substring
        System.out.println("Substring (0,5): " + str1.substring(0,5));

        // 10. Replace
        System.out.println("Replace 'World' with 'Java': " + str1.replace("World", "Java"));

        // 11. Trim spaces
        String str4 = "   Trim me   ";
        System.out.println("Trimmed string: '" + str4.trim() + "'");

        // 12. Split string
        String[] words = str1.split(" ");
        System.out.print("Split words: ");
        for(String word : words) {
            System.out.print(word + " ");
        }
    }
}