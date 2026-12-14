class Solution {
    public boolean isAnagram(String s, String t) {
        // if(s.length() != t.length()) return false;
        // char[] sArr = s.toCharArray();
        // char[] tArr = t.toCharArray();
        // Arrays.sort(sArr);
        // Arrays.sort(tArr);

        // for(int i = 0; i < s.length(); i++) {
        //     if(sArr[i] != tArr[i]) {
        //         return false;
        //     }
        // }
        // return true;

        int[] freq = new int[26];
        for(int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }
        for(int i = 0; i < t.length(); i++) {
            freq[t.charAt(i) - 'a']--;
        }
        for(int fre: freq) {
            if(fre != 0)
                return false;
        }
        return true;
    }
}