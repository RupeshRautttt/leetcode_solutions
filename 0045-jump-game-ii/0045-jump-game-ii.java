class Solution {
    public int jump(int[] nums) {
        int jumps=0;
        int n=nums.length;
        int l=0,r=0;
        while(r<n-1){
            int foremost=0;
            for(int ind=l;ind<=r;ind++){
                foremost=Math.max(foremost,ind+nums[ind]);

            }
            l=r+1;
            r=foremost;

            jumps+=1;

        }
        return jumps;
    }
}