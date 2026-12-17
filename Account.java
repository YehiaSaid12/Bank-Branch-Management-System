package bankbranchds;
public class Account {
    // changed balance from int to long so i can prevent integer overflow.
    int number;
    String name;
    long balance;
    Account next;
    public Account(int number, String name) {
        this.number = number;
        this.name = name;
        balance = 0;
        next = null;
    }
    public void display() {
        System.out.println("Account Number: " + number);
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
    }
}
