class Solution {
    public String minWindow(String s, String t) {
        int[] Have=new int[256];
        int[] Need=new int[256];
        int low=0;
        int start=0;
        int high=0;
        int res=Integer.MAX_VALUE;
        for(int i=0;i<t.length();i++){
            char right=t.charAt(i);
            Need[right-'\0']++;
        }
        for(high=0;high<s.length();high++){
            char current=s.charAt(high);
            Have[current-'\0']++;
            while(sahi(Have,Need)){
                int len=high-low+1;
                if(len<res){
                    res=len;
                    start=low;
                }
                Have[s.charAt(low)-'\0']--;
                low++;
            }
            
        }
        if (res == Integer.MAX_VALUE) {
            return "";
        }
        return s.substring(start, start + res);
    }
    boolean sahi(int[] Have,int[] Need){
        for(int i=0;i<256;i++){
            if(Have[i]<Need[i])
            return false;

        }
        return true;
    }
}