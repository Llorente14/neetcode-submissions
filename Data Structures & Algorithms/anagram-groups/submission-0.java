class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> map = new HashMap<>();
        for(String word : strs){
            String wordKey = "";
            if(word.equals("") || word != null){
                char[] charArr = word.toCharArray();
                Arrays.sort(charArr); 
                wordKey = new String(charArr);
            }
            map.putIfAbsent(wordKey, new ArrayList<>());
            map.get(wordKey).add(word);
        }
        return new ArrayList<>(map.values());
    }
}
