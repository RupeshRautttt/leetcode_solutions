class Solution {
    public int climbStairs(int n) {
        HashMap<Integer,Integer> map=new HashMap<>();
        
        return fn(0,n,map);
        
    }
    public int fn(int i,int n,HashMap<Integer,Integer> map){
            if(i==n) return 1;
            else if(i>n) return 0;
            if(map.containsKey(i)) return map.get(i);
            int a1=fn(i+1,n,map);
            int a2=fn(i+2,n,map);
            int ans=a1+a2;
            map.put(i,ans);
            return ans;
        }
}