class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character,Integer> map = new HashMap<>();
        int maxFreq = 0, left = 0, maxSize = 0;
        for(int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            map.put(ch, map.getOrDefault(ch,0) + 1);

            maxFreq = Math.max(maxFreq,map.get(ch));
            int nonRepeatingCharactersLength = i - left + 1 - maxFreq;
            boolean validWindow = nonRepeatingCharactersLength <= k;

            if(validWindow) {
                maxSize = Math.max(maxSize,i - left + 1);
            } else {
                map.put(s.charAt(left), map.get(s.charAt(left)) - 1);
                left++;
            }
        }   
        return maxSize;
    }
}