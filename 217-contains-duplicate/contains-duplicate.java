class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int num : nums) {
            if(set.contains(num))
                return true;
            set.add(num);
        }
        return false;

        // return set.size() != nums.length;

        // Map<Integer, Integer> map = new HashMap<>();
    }
}