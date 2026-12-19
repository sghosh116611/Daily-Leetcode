class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length - 1;
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();

        for(int i = 0; i <= n - 2; i++) {
            if(i > 0 && nums[i] == nums[i - 1]) continue;

            int left = i + 1;
            int right = n;

            while(left < right) {

                long sum = nums[i] + nums[left] + nums[right];
                if(sum == 0L) {
                    List<Integer> ans = new ArrayList<>();
                    ans.add(nums[i]);
                    ans.add(nums[left]);
                    ans.add(nums[right]);

                    result.add(ans);

                    while(left + 1 <= n && nums[left] == nums[left + 1]) left++;
                    while(right - 1 >= 0 && nums[right] == nums[right - 1]) right--;
                    
                    left++;
                    right--;
                } 
                else if(sum > 0) right--;
                else left++;
            }
        }

        return result;
    }
}