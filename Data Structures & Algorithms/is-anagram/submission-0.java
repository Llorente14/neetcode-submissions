class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> table = new HashMap<>();
        for(Character c : s.toCharArray()){
            table.put(c, table.getOrDefault(c, 0)+1);
        }
        for(Character c : t.toCharArray()){
            table.put(c, table.getOrDefault(c, 0)-1);
        }
        for(Integer count : table.values()){
            if(count != 0){
                return false;
            }
        }
            return true;
    }
}
