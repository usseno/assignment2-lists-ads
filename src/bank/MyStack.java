package bank;

public class MyStack {
    private String[] arr;
    private int top;
    private int capacity;


    public MyStack(int size) {
        capacity = size;
        arr = new String[capacity];
        top = -1;
    }


    public void push(String x) {
        if (top == capacity - 1) {
            System.out.println("Stack Overflow");
            return;
        }
        arr[++top] = x;
    }


    public String pop() {
        if (top == -1) {
            System.out.println("Stack Underflow");
            return null;
        }
        return arr[top--];
    }


    public String peek() {
        if (top == -1) {
            System.out.println("Stack is Empty");
            return null;
        }
        return arr[top];
    }


    public boolean isEmpty() {
        return top == -1;
    }


    public void display() {
        if (top == -1) {
            System.out.println("No transactions.");
            return;
        }

        for (int i = top; i >= 0; i--) {
            System.out.println(arr[i]);
        }
    }
}