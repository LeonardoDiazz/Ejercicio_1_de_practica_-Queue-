public class ArrayQueue<T> {
    private Object[] elements;
    private int front;
    private int rear;
    private int size;
    private int count;

    public ArrayQueue(int size) {
        this.size = size;
        elements = new Object[size];
        front = 0;
        rear = -1;
        count = 0;
    }

    public void enqueue(T value) {
        if (count == size) {
            System.out.println("Queue llena");
            return;
        }
        rear = (rear + 1) % size;
        elements[rear] = value;
        count++;
    }

    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (isEmpty()) {
            return null;
        }
        T value = (T) elements[front];
        front = (front + 1) % size;
        count--;
        return value;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public int size() {
        return count;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < count; i++) {
            int index = (front + i) % size;
            sb.append(elements[index]);
            if (i < count - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    public void reverse() {
        MyStack<T> stack = new MyStack<>(size);

        while (!isEmpty()) {
            stack.push(dequeue());
        }

        while (!stack.isEmpty()) {
            enqueue(stack.pop());
        }
    }
}
