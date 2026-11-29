

public class GroupAnagrams {
    public static void main(String[] args) {

        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};

        boolean[] visited = new boolean[strs.length];

        for (int i = 0; i < strs.length; i++) {

            if (visited[i]) {
                continue;
            }

            System.out.print("[" + strs[i]);

            visited[i] = true;

            for (int j = i + 1; j < strs.length; j++) {

                if (visited[j]) {
                    continue;
                }

                if (strs[i].length() == strs[j].length()) {

                    int[] count = new int[26];

                    for (int k = 0; k < strs[i].length(); k++) {
                        count[strs[i].charAt(k) - 'a']++;
                        count[strs[j].charAt(k) - 'a']--;
                    }

                    boolean same = true;

                    for (int k = 0; k < 26; k++) {
                        if (count[k] != 0) {
                            same = false;
                            break;
                        }
                    }

                    if (same) {
                        System.out.print(", " + strs[j]);
                        visited[j] = true;
                    }
                }
            }

            System.out.println("]");
        }
    }
}
