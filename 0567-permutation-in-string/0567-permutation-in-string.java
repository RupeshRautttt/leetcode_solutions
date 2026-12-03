class Solution {
    public boolean checkInclusion(String s1, String s2) {

        int m = s1.length();
        int n = s2.length();

        if (m > n) return false;

        HashMap<Character, Integer> map = new HashMap<>();

        // Store frequencies of s1
        for (int i = 0; i < m; i++) {
            char ch = s1.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int left = 0;

        for (int right = 0; right < n; right++) {

            char curr = s2.charAt(right);

            if (map.containsKey(curr)) {
                map.put(curr, map.get(curr) - 1);
            }

            int len = right - left + 1;

            if (len > m) {

                char ch = s2.charAt(left);

                if (map.containsKey(ch)) {
                    map.put(ch, map.get(ch) + 1);
                }

                left++;
            }

            if (right - left + 1 == m) {

                boolean found = true;

                for (int val : map.values()) {
                    if (val != 0) {
                        found = false;
                        break;
                    }
                }

                if (found) return true;
            }
        }

        return false;
    }
}