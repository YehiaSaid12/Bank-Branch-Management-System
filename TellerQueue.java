package bankbranchds;
public class TellerQueue {
    //OLD ARRAY DECLARATION -->TellerRequest[] items = new TellerRequest[3];.
    // changed because the pdf requires constants specifically.
    static final int CAPACITY = 3;
TellerRequest[] items = new TellerRequest[CAPACITY];
    int front = 0;
    int size = 0;
    public boolean isEmpty() { return size == 0; }
    public boolean isFull() { return size == items.length; }
    public boolean enqueue(TellerRequest request) {
        if (isFull()) return false;
        int rear = (front + size) % items.length;
        items[rear] = request;
        size++;
        return true;
    }
    public TellerRequest dequeue() {
        if (isEmpty()) return null;
        TellerRequest result = items[front];
        items[front] = null;
        front = (front + 1) % items.length;
        size--;
        return result;
    }
    public TellerRequest peek() { return isEmpty() ? null : items[front]; }
    public boolean contains(int accountNo) {
        for (int i = 0; i < size; i++)
            if (items[(front + i) % items.length].accountNo == accountNo) return true;
        return false;
    }
    public int count() { return size; }
    public void display() {
        if (isEmpty()) System.out.println("Waiting line is empty.");
        for (int i = 0; i < size; i++)
            System.out.println((i + 1) + ". " + items[(front + i) % items.length]);
    }
}
