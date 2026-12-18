class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        int max = Integer.MIN_VALUE;

        for(int n : nums) {
            max = Math.max(n,max);
            set.add(n);
        }
        System.out.println(set);

        int maxCount = 0;
        // while(max >= 0) {
        //     if(set.contains(max))
        //         count++;
        //     else 
        //         count = 0;
        //     maxCount = Math.max(count,maxCount);
        //     max--;
        // }

        for(int num : nums) {
            if(set.contains(num - 1)) continue;
            int count = 1;
            while(set.contains(num + 1)) {
                count++;
                set.remove(num + 1);
                num++;
            }
            maxCount = Math.max(count,maxCount);
        }
        return maxCount;
    }
}