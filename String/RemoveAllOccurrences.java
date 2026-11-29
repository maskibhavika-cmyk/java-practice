
public class RemoveAllOccurrences {
    public static void main(String[] args) {

        String s = "daabcbaabcbc";  // Original string
        String part = "abc";       // Remove karne wala part

        while (s.contains(part)) { // Jab tak part string mein hai

            int index = s.indexOf(part); // Part ka index find karo

            s = s.substring(0, index) + 
                s.substring(index + part.length());
                // Part ko remove kar diya
        }

        System.out.println(s); // Final answer print
    }
}
