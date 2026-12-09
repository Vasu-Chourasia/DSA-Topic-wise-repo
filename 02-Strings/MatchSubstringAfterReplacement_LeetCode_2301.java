
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] map = new boolean[128][128];

        for (char[] m : mappings)
            map[m[0]][m[1]] = true;

        int n = s.length(), k = sub.length();

        for (int i = 0; i <= n - k; i++) {
            boolean ok = true;

            for (int j = 0; j < k; j++) {
                char a = sub.charAt(j);
                char b = s.charAt(i + j);

                if (a != b && !map[a][b]) {
                    ok = false;
                    break;
                }
            }

            if (ok) return true;
        }

        return false;
    }
}
