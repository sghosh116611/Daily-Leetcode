class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // Count Frequency of each number
        Map<Integer,Integer> map = new HashMap<>();
        for(int num: nums) {
            map.put(num, map.getOrDefault(num,0) + 1);
        }

        // Place each number in their corresponding frequency bucket
        int n = nums.length;
        List<Integer>[] bucket = new List[nums.length + 1];
        for(int num: map.keySet()) {
            int freq = map.get(num);
            if(bucket[freq] == null) {
                bucket[freq] = new ArrayList<>();
            }
            bucket[freq].add(num);
        }

        // Debug
        for(int i = 0; i <= n; i++) {
            if(bucket[i] != null)
                System.out.println(i + "-->" + bucket[i].toString());
        }

        int[] res = new int[k];
        for (int i = n; i > 0 && k > 0; i--) {
            List<Integer> bucketNums = bucket[i];

            if (bucketNums != null) {
                for (int num : bucketNums) {
                    if (k == 0) break;

                    res[res.length - k] = num;
                    k--;
                }
            }
        }

        return res;
    }
 }