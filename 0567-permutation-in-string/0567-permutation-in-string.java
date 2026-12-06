class Solution {
    public boolean checkInclusion(String s1, String s2) {

        int m = s1.length();
        int n = s2.length();

        if(m > n) return false;

        int[] arr = new int[26];

        // Store frequency of s1
        for(int i = 0; i < m; i++) {
            arr[s1.charAt(i) - 'a']++;
        }

        int left = 0;

        for(int right = 0; right < n; right++) {

            arr[s2.charAt(right) - 'a']--;

            if(right - left + 1 > m) {
                arr[s2.charAt(left) - 'a']++;
                left++;
            }

            if(right - left + 1 == m) {

                boolean found = true;

                for(int val : arr) {
                    if(val != 0) {
                        found = false;
                        break;
                    }
                }

                if(found) return true;
            }
        }

        return false;
    }
}