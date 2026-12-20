class MinStack {
    private ArrayList<Integer> st;
    private ArrayList<Integer> minSt;
    public MinStack() {
        st = new ArrayList<>();
        minSt = new ArrayList<>();
    }
    
    public void push(int val) {
        st.add(val);
        if(st.size() == 1){
            minSt.add(st.getLast());
        }
        else if(st.getLast() < minSt.getLast()){
            minSt.add(st.getLast());
        }else{
            minSt.add(minSt.getLast());
        }
    }
    
    public void pop() {
        st.removeLast();
        minSt.removeLast();
    }
    
    public int top() {
        return st.getLast();
    }
    
    public int getMin() {
        return minSt.getLast();
    }
}
