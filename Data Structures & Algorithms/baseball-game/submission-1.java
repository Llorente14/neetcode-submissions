class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st = new Stack<>();
        int res = 0;
        for(String op:operations){
            if(op.equals("+")){
                int temp1 = st.pop();
                int temp2 = st.peek();
                st.push(temp1);
                st.push(st.peek()+temp2);
            }else if(op.equals("D")){
                st.push(st.peek()*2);
            }else if(op.equals("C")){
                st.pop();
            }else{
                st.push(Integer.parseInt(op));
            }
        }
        for(int i: st){
            res+=i;
        }
        return res;
    }
}