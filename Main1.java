class MyStack {
    private int[] arr;
    private int top;
    private int capacity;

    public MyStack(int size) {
        arr = new int[size];
        capacity = size;
        top = -1;
    }

    public void push(int x) {
        if (top == capacity - 1) return;
        arr[++top] = x;
    }

    public int pop() {
        if (isEmpty()) return -1;
        return arr[top--];
    }

    public int peek() {
        if (isEmpty()) return -1;
        return arr[top];
    }

    public int size() {
        return top + 1;
    }

    public boolean isEmpty() {
        return top == -1;
    }
}

public class Main1 {
    public static void main(String[] args) {
        MyStack st = new MyStack(10);

        st.push(30);
        st.push(10);
        st.push(20);
        st.push(40);
        st.push(50);

        System.out.println(st.peek());     
        System.out.println(st.size());     
        System.out.println(st.isEmpty());  
        System.out.println(st.pop());      
        System.out.println(st.pop());     
        System.out.println(st.peek());     
        System.out.println(st.size());     
        System.out.println(st.isEmpty());  
    }
}
