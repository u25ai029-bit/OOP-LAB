// Interface definition
interface QueueImpl 
{
    void insert(int item) throws Exception;
    void delete() throws Exception;
    void display();
}

// Class implementing the Queue interface
class QueueDemo implements QueueImpl 
{

    int[] queue = new int[10];   // Queue array of size 10
    int front = -1;
    int rear = -1;
    int maxSize = 10;

    // Method to insert element into queue
    public void insert(int item) throws Exception 
    {
        if (rear == maxSize - 1) {
            throw new Exception("Queue Overflow: Queue is full");
        }

        if (front == -1) {
            front = 0;
        }

        rear++;
        queue[rear] = item;
        System.out.println(item + " inserted into queue");
    }

    // Method to delete element from queue
    public void delete() throws Exception {
        if (front == -1 || front > rear) {
            throw new Exception("Queue Underflow: Queue is empty");
        }

        System.out.println(queue[front] + " deleted from queue");
        front++;

        // Reset when queue becomes empty
        if (front > rear) {
            front = rear = -1;
        }
    }

    // Method to display queue elements
    public void display() {
        if (front == -1) {
            System.out.println("Queue is empty");
            return;
        }

        System.out.print("Queue elements: ");
        for (int i = front; i <= rear; i++) {
            System.out.print(queue[i] + " ");
        }
        System.out.println();
    }
}

// Main class
public class MainQueue {
    public static void main(String[] args) {

        QueueDemo q = new QueueDemo();

        try {
            // Insert elements
            q.insert(10);
            q.insert(20);
            q.insert(30);
            q.display();

            // Delete elements
            q.delete();
            q.display();

            // Underflow condition
            q.delete();
            q.delete();
            q.delete();   // causes underflow exception

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            // Overflow condition
            for (int i = 1; i <= 11; i++) {
                q.insert(i);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
