class Solution {
    // baca tiap loop, nums[i] != val
    // jika iya, pindahkan ke slot indeks k -> k++ 
    // jika tidak, biarkan saja dan next ke indeks berikutnya
    // return k
    public int removeElement(int[] nums, int val) {
        int k = 0;
        for(int i = 0 ; i< nums.length; i++){
            if(nums[i]!= val){
                nums[k] = nums[i];
                k++;
            }
        }
        return k;
    }
}