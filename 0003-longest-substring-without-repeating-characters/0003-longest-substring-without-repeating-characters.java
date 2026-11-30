class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character,Integer> map = new HashMap<>();
        int n = s.length();
        int i=0;
        int j=0;
        int maxLen = 0;
        while(j<n){
            while(map.containsKey(s.charAt(j))){
                map.put(s.charAt(i),map.get(s.charAt(i))-1);
                if(map.get(s.charAt(i)) == 0){
                    map.remove(s.charAt(i));
                }
                i++;
            }
            map.put(s.charAt(j),map.getOrDefault(s.charAt(j),0)+1);
            maxLen = Math.max(maxLen,j-i+1);
            j++;
        }
        return maxLen;
    }
}