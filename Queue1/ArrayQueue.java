import java.util.Stack;

public class ArrayQueue<T> {
    private Object[] data;
    private int front; // primero en la fila
    private int rear;  // posición del siguiente dato
    private int size;  // cantidad de elementos

    public ArrayQueue() {
        this(10);
    }

    public ArrayQueue(int tam) {
        this.data = new Object[tam];
        this.front = 0;
        this.rear = 0;
        this.size = 0;
    }

    @SuppressWarnings("unchecked")
    public T poll() {
        if (isEmpty()) {
            System.out.println("La queue está vacía");
            return null;
        }
        T result = (T) data[front];
        data[front] = null;
        front = (front + 1) % data.length;
        size--;
        return result;
    }

    public void offer(T element) {
        if (size == data.length) {
            System.out.println("La queue está llena");
            return;
        }
        data[rear] = element;
        rear = (rear + 1) % data.length;
        size++;
    }

    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            System.out.println("La queue está vacía");
            return null;
        }
        return (T) data[front];
    }

    public void print() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < size; i++) {
            sb.append(data[(front + i) % data.length]);
            if (i < size - 1) sb.append(", ");
        }
        sb.append("]");
        System.out.println(sb.toString());
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return this.size;
    }

    @SuppressWarnings("unchecked")
    public void reverse() {
        Stack<T> stack = new Stack<>();

        while (!isEmpty()) {
            stack.push(poll());
        }

        while (!stack.isEmpty()) {
            offer(stack.pop());
        }
    }
}
