class Solution {
    public boolean circularArrayLoop(int[] nums) {
        int n = nums.length;
        // Try every index as a possible starting point
        for(int i = 0; i < n; i++) {
            // Both pointers start from the same index
            int slow = i;
            int fast = i;
            // Remember the direction: positive or negative
            boolean forward = nums[i] > 0;
            while(true) {
                // Move slow pointer one step
                slow = next(nums, slow, n);
                // Stop if invalid movement or direction changes
                if(slow == -1 || (nums[slow] > 0) != forward)
                    break;
                // Move fast pointer one step
                fast = next(nums, fast, n);
                // Check whether fast movement is valid
                if(fast == -1 || (nums[fast] > 0) != forward)
                    break;
                // Move fast pointer another step
                fast = next(nums, fast, n);
                // Check validity again
                if(fast == -1 || (nums[fast] > 0) != forward)
                    break;
                // If slow and fast meet, a cycle exists
                if(slow == fast)
                    return true;
            }
        }
        // No valid cycle found
        return false;
    }

    // Function to calculate the next index
    private int next(int[] nums, int curr, int n) {
        // Calculate next index with circular movement
        // Handles both positive and negative values
        int next = ((curr + nums[curr]) % n + n) % n;
        // A cycle cannot consist of just one element
        if(next == curr)
            return -1;
        return next;
    }
}