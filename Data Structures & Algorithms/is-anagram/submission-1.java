class Solution {
    public boolean isAnagram(String s, String t) {
        char[] st = s.toCharArray();
        char[] ts = t.toCharArray();
        Arrays.sort(st);
        Arrays.sort(ts);
        if(Arrays.equals(st,ts)){
            return true;
        }
        return false;

    }
}
