class MinStack {
    Stack<Long> st=new Stack<>();
    long mini;
    public MinStack() {
        mini=Long.MAX_VALUE;
    }
    
    public void push(int val) {
        long value=val;
        if(st.isEmpty()){
            mini=value;
            st.push(value);
        }
        else{
            if(value<mini){
                st.push(2*value-mini);
                mini=value;
            }
            else{
                st.push(value);
            }
        }
    }
    
    public void pop() {
        if(st.isEmpty()){
            return;
        }
        long x=st.pop();
        if(x<mini){
            mini=2*mini-x;
        }
    }
    
    public int top() {
        long x=st.peek();

        if(x<mini){
            return (int) mini;
        }
        return (int) x;
    }
    
    public int getMin() {
        return (int) mini;
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */