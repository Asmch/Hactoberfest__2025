class Pair{
    int x,y;
    Pair(int x,int y)
    {
        this.x=x;
        this.y=y;
    }
}
class MinStack {
    Stack<Pair> st;
    public MinStack() {
        st=new Stack<>();
    }
    
    public void push(int val) {
        if(st.isEmpty())
        {
            st.push(new Pair(val,val));
        }
        else{
            int cr_min=Math.min(val,st.peek().y);
            st.push(new Pair(val,cr_min));
        }
        
    }
    
    public void pop() {
        if(st.isEmpty())
        {
            return;
        }
        st.pop();
    }
    
    public int top() {
        return st.peek().x;
    }
    
    public int getMin() {
        return st.peek().y;
    }
}
