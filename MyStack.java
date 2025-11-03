public class MyStack<T> {
    private Object[] elements;
    private int top;
    private int size;

    public MyStack(int size) {
        this.size = size;
        elements = new Object[size];
        top = -1;
    }

    public void push(T value) {
        if (top < size - 1) {
            elements[++top] = value;
        }
    }

    @SuppressWarnings("unchecked")
    public T pop() {
        if (top >= 0) {
            return (T) elements[top--];
        }
        return null;
    }

    public boolean isEmpty() {
        return top == -1;
    }
}
