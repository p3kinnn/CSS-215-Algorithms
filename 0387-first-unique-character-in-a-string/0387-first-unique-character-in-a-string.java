class Solution {
    public int firstUniqChar(String s) {
      int[] arr = new int[26];
      for (int i = 0; i < s.length(); i++) {
        char ch = s.charAt(i);
        int num = ch - 'a';
        arr[num]++;
      }
      for (int j = 0; j < s.length(); j++) {
        if (arr[s.charAt(j) - 'a'] == 1) {
            return j;
        }
      }
      return -1;
    }
}