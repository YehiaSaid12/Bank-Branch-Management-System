package bankbranchds;
public class UndoStack {
    //OLD array declaration --> Transaction[] items = new Transaction[20];
    // changed because the pdf requires constants specifically.

    static final int CAPACITY = 20;
    Transaction[] items = new Transaction[CAPACITY];
    int top = -1;
    public boolean isEmpty() { return top == -1; }
    public boolean isFull() { return top == items.length - 1; }
    public boolean push(Transaction transaction) {
        if (isFull()) return false;
        items[++top] = transaction;
        return true;
    }
    public Transaction pop() {
        if (isEmpty()) return null;
        Transaction transaction = items[top];
        items[top--] = null;
        return transaction;
    }
    public Transaction peek() { return isEmpty() ? null : items[top]; }
    public boolean contains(int accountNo) {
        for (int i = 0; i <= top; i++)
            if (items[i].accountnum == accountNo) return true;
        return false;
    }
    public int count() { return top + 1; }
    public void display() {
        if (isEmpty()) System.out.println("Undo stack is empty.");
        for (int i = top; i >= 0; i--) items[i].display();
    }
}
