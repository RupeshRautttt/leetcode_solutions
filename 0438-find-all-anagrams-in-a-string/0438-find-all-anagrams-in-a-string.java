class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int[] arr=new int[26];
        List<Integer> res=new ArrayList<>();
        int left=0;
        int m=p.length();
        int n=s.length();
        for(int i=0;i<m;i++){
            arr[p.charAt(i)-'a']++;
        }
        for(int right=0;right<n;right++){
            arr[s.charAt(right)-'a']--;
            if(right-left+1>m){
                arr[s.charAt(left)-'a']++;
                left++;
            }
            if(right-left+1==m){
                boolean valid=true;
                for(int i=0;i<26;i++){
                    if(arr[i]!=0){
                        valid = false;
                        break;

                    }
                }
                if(valid){
                    res.add(left);
                }
            }
        }
        return res;
    }
}