class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max = 0;
        int cur = 0;
        for(int a : nums){
            if(a == 1){
                cur += 1;   
                if(cur> max){
                    max = cur;
                }
            }else{
                cur = 0;
            }
        }
        return max;
    }
}