package org.example;

import org.w3c.dom.Node;

public class QueueArray<T> {
    private T[] queue;
    private int front;
    private int rear;
    private int count;
    private int maxSize;

    public QueueArray(int size) {
        maxSize = size;
        queue = (T[]) new Object[maxSize];
        front = 0;
        rear = 0;
        count = 0;
    }

    public boolean isEmpty() {
        return (count == 0);
    }

    public boolean isFull() {
        return (count == maxSize);
    }

    public void enqueue(T value) {
        if (!isFull()) {
            queue[rear] = value;
            rear = (rear + 1) % maxSize;
            count++;
        }
    }

    public T dequeue() {
        if (!isEmpty()) {
            T value = queue[front];
            front = (front + 1) % maxSize;
            count--;
            return value;
        }
        return null;
    }

    public T peek() {
        if (!isEmpty()) {
            return queue[front];
        }
        else
            return null;
    }
    public void clear() {
        while (!isEmpty()){
            T value = dequeue();
            System.out.println(value);
        }
    }


}

