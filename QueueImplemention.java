
// Implemention Queue 

import java.util.*;

public class Queue1 {
    static void main() {
        // Create Queue
        Deque<Integer> queue  = new ArrayDeque<>();
        // Insertion
        queue.offer(10);
        // Check size
        System.out.println("Size of Queue is " + queue.size());
        queue.offer(20);
        System.out.println("Front ele is " + queue.peek());
        queue.offer(30);
        // Remove element
        System.out.println("Remove ele iss " + queue.poll());
        System.out.println("Size of Queue is " + queue.size());

        // Empty Check
        if(queue.isEmpty()){
            System.out.println("True");
        }else{
            System.out.println("False");
        }
    }
}

// Implemention Queue ussing Array 



public class Queue2 {
    static class MyQueue{

        // Data Members
        int[]arr;
        int front ;
        int rear;
        int size;
        int capacity;

        // Constructor
       public  MyQueue(int n){
           arr = new int[n];
            capacity = n;
            front = 0;
            rear = -1;
            size = 0;
        }
        // Insert element at rear
        public boolean enqueue(int x) {
            // OverFlow condition check
            if (isFull()) {
                return false;
            } else {
                rear++;
                arr[rear] = x;
                size++;
                return true;
            }
        }
        //Remove Front element
        public int  dequeue(){
           if(isEmpty()){
               return -1;
           }else{
               int removedVal = arr[front];
               arr[front] = -1;
               front++;
               size--;
               return removedVal;
           }
        }
        // get Front element
        public int getFront(){
           if(isEmpty()){
               return -1;
           }else{
               return arr[front];
           }
        }
        // get rear element
        public int getRear(){
           if(isEmpty()){
               return -1;
           }else{
               return arr[rear];
           }
        }
        // get size
        public int getSize(){
           return size;
        }
        // Check empty
        public boolean isEmpty(){
           if(size == 0){
               return true;
           }else{
               return false;
           }
        }
        // Check QueueisFull
        public boolean isFull(){
           if(rear == capacity -1){
               return true;
           }else{
               return false;
           }
        }

    }
    static void main() {
        MyQueue q = new MyQueue(5);
        System.out.println(q.enqueue(10));
        System.out.println(q.enqueue(20));
        System.out.println(q.enqueue(30));

        System.out.println("Front ele is " + q.getFront());
        System.out.println("Rear ele is " + q.getRear());
        System.out.println("Size of queue is " + q.getSize());

        System.out.println("removed " + q.dequeue());
        System.out.println("front ele is " + q.getFront());

        System.out.println("IsEmpty " + q.isEmpty());
        System.out.println("Is full " + q.isFull());
    }
}