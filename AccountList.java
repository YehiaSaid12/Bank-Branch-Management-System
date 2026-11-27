package bankbranchds;
public class AccountList {
    Account head;
    int nextNumber = 5001;
    public Account open(String name) {
        Account account = new Account(nextNumber++, name);
        if (head == null) head = account;
        else {
            Account temp = head;
            while (temp.next != null) temp = temp.next;
            temp.next = account;
        }
        return account;
    }
    public Account find(int number) {
        Account temp = head;
        while (temp != null) {
            if (temp.number == number) return temp;
            temp = temp.next;
        }
        return null;
    }
    public boolean remove(int number) {
        if (head == null) return false;
        if (head.number == number) {
            head = head.next;
            return true;
        }
        Account temp = head;
        while (temp.next != null) {
            if (temp.next.number == number) {
                temp.next = temp.next.next;
                return true;
            }
            temp = temp.next;
        }
        return false;
    }
    public int count() {
        int result = 0;
        Account temp = head;
        while (temp != null) { result++; temp = temp.next; }
        return result;
    }
    public void display() {
        if (head == null) System.out.println("No accounts.");
        Account temp = head;
        while (temp != null) {
            temp.display();
            System.out.println("--------------------");
            temp = temp.next;
        }
    }

    
public long totalBalance() {
    long total = 0;
    Account temp = head;

    while (temp != null) {
        total += temp.balance;
        temp = temp.next;
    }

    return total;
}

}
