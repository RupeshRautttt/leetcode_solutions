import java.util.*;
class Solution {
    public int findContentChildren(int[] g, int[] s) {
        int l=0,r=0;
       
        int m=g.length,n=s.length;
        Arrays.sort(g);
        Arrays.sort(s);
        while(l<m && r<n){
            if(s[r]>=g[l]){
                r+=1;
                l++;
            } 
            else{
                r++;
            }
           
        }
        return l;
    }
}