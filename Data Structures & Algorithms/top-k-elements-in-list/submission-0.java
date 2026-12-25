class Solution {
    // 1. Simpan key dan freq di HashMap.
    // 2. Lalu sort kedalam list
    // 3. Ambil top-K index di list
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        
        for(int i : nums){
            if(map.containsKey(i)){
                map.put(i, map.getOrDefault(i, 0)+1);
            }else{
                map.put(i, 1);
            }
        }
        int[] table = new int[k];
        ArrayList<Integer> list = new ArrayList<>(map.keySet());
        list.sort((a,b) -> map.get(b) - map.get(a));
        for (int i = 0; i < k; i++) {
            table[i] = list.get(i);
        }
        return table;
    }
}
