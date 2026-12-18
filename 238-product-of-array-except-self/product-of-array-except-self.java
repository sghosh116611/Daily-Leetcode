class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int suffix[] = new int[n];
        suffix[n - 1] = 1;

        for(int i = n - 2; i >= 0; i--) {
            suffix[i] = nums[i + 1] * suffix[i + 1];
        }

        for(int su : suffix) {
            System.out.println(su);
        }

        int preFix = 1;
        for(int i = 1; i < n; i++) {
            preFix *= nums[i - 1];
            suffix[i] *= preFix;
        }

        return suffix;
    }
}