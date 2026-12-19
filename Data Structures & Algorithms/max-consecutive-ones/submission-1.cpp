class Solution {
public:
    int findMaxConsecutiveOnes(vector<int>& nums) {
        bool flag = false;
        int maxNum = 0;
        int temp = 0;
        for(int i = 0; i < nums.size();i++){
            if(nums[i] == 1){
                flag = true;
            }else{
                flag = false;
                if(maxNum > temp){
                    temp = maxNum;
                }
                maxNum = 0;
            }
            if(flag){
                maxNum += 1;
            }
        }
        if(maxNum < temp){
            return temp;
        }else{
        return maxNum;
        }
    }
};