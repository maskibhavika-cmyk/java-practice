
public class PermutationString {
    public static void main(String[] args) {

        String s1 = "ab";
        String s2 = "eidbaooo";

        int[] a = new int[26];
        int[] b = new int[26];

        boolean found = false;

        if  (s1.length()  > s2.length()) {
            System.out.println(false);
            return;
        }

        for (int i = 0; i < s1.length(); i++) {
            a[s1.charAt(i) - 'a']++;
            b[s2.charAt(i) - 'a']++;
        }

        for (int i = 0; i <= s2.length() - s1.length(); i++) {

            boolean same = true;

            for (int j = 0; j < 26; j++) {
                if (a[j] != b[j]) {
                    same = false;
                    break;
                }
            }

            if (same) {
                found = true;
                break;
            }

            if (i + s1.length() < s2.length()) {
                b[s2.charAt(i) - 'a']--;
                b[s2.charAt(i + s1.length()) - 'a']++;
            }
        }

        System.out.println(found);
    }
}
