
public class ArrayQueue<T> {

    private int front, rear, count;
    private static final int DEFAULT_CAPACITY = 4;
    private T[] queue;

    public ArrayQueue(int capacity) {

        if (capacity <= 0) {
            throw new IllegalArgumentException("Invalid capacity");
        }

        front = 0;
        rear = 0;
        count = 0;

        queue = (T[]) new Object[capacity];
    }

    public ArrayQueue() {
        this(DEFAULT_CAPACITY);
    }

    public boolean isEmpty() {
        return count == 0;
    }

    // Check if queue is full
    public boolean isFull() {
        return count == queue.length;
    }

    // Return number of elements
    public int size() {
        return count;
    }

    public int capacity() {
        return queue.length;
    }

    public int getFront() {
        return isEmpty() ? -1 : front;
    }

    public int getRear() {
        return isEmpty() ? -1 :
                (rear - 1 + queue.length) % queue.length;
    }

    public void enqueue(T element) {

        if (isFull()) {
            expandCapacity();
        }

        queue[rear] = element;
        rear = (rear + 1) % queue.length;
        count++;
    }

    public void expandCapacity() {

        T[] larger = (T[]) new Object[queue.length * 2];

        int index = front;

        for (int i = 0; i < count; i++) {
            larger[i] = queue[index];
            index = (index + 1) % queue.length;
        }

        queue = larger;
        front = 0;
        rear = count;

        System.out.println("Capacity expanded to " + queue.length);
    }

    public T dequeue() {

        if (isEmpty()) {
            System.out.println("The Queue is Empty!");
            return null;
        }

        T removedElement = queue[front];

        queue[front] = null;
        front = (front + 1) % queue.length;
        count--;

        return removedElement;
    }

    public T first() {

        if (isEmpty()) {
            return null;
        }

        return queue[front];
    }

    public T last() {

        if (isEmpty()) {
            return null;
        }

        return queue[(rear - 1 + queue.length) % queue.length];
    }

    public void display() {

        if (isEmpty()) {
            System.out.println("The Queue is Empty!");
            return;
        }

        int index = front;

        for (int i = 0; i < count; i++) {
            System.out.println(queue[index]);
            index = (index + 1) % queue.length;
        }
    }

    public void reset() {

        for (int i = 0; i < queue.length; i++) {
            queue[i] = null;
        }

        front = 0;
        rear = 0;
        count = 0;

        System.out.println("Queue has been reset!");
    }
}
