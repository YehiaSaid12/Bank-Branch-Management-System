package bankbranchds;
public class TransactionLog {
    // old array declaration --> Transaction[] items = new Transaction[100];
    // changed because the pdf requires constants specifically.

    static final int CAPACITY = 100;
    Transaction[] items = new Transaction[CAPACITY];
    int size = 0;
    int lastComparisons = 0;
    public boolean isFull() { return size == items.length; }
    public boolean add(Transaction transaction) {
        if (isFull()) return false;
        items[size++] = transaction;
        return true;
    }
    // Transaction numbers are inserted in ascending order.
    // Returns the array index, or -1 if the number does not exist.
    public int binarySearch(int number) {
        int low = 0, high = size - 1;
        lastComparisons = 0;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            lastComparisons++;
            if (items[mid].number == number) return mid;
            if (items[mid].number < number) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }
    public int getLastComparisons() { return lastComparisons; }
    public void displayByAccount(int accountNo) {
        boolean found = false;
        for (int i = 0; i < size; i++) {
            if (items[i].accountnum == accountNo) {
                items[i].display();
                found = true;
            }
        }
        if (!found) System.out.println("No transactions for that account.");
    }
    public int reversedCount() {
        int result = 0;
        for (int i = 0; i < size; i++) if (items[i].reversed) result++;
        return result;
    }
    public int count() { return size; }
    public void display() {
        if (size == 0) System.out.println("No transactions available.");
        for (int i = 0; i < size; i++) items[i].display();
    }
}
