class Solution {
    public int calPoints(String[] operations) {
        int[] ans = new int[operations.length];
        int top = 0;
        int result = 0;
        
        for(int i = 0; i < operations.length; i++){
                
            if(operations[i].equals("+") && operations.length >=2){
                ans[top] = ans[top-1] + ans[top-2];
                top++;
            }else if(operations[i].equals("D")){
                ans[top] = ans[top-1] * 2;
                top++;
            }else if(operations[i].equals("C")){
                top--;
            }else{
                ans[top] = Integer.parseInt(operations[i]);
                top++;
            }
            }
            for(int i =0;i<top;i++){
                result += ans[i];
            }
            
            
        
        return result;
    }
}