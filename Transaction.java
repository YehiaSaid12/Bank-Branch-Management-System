package bankbranchds;
public class Transaction {
    int number;
    int accountnum;
    int type;
    int amount;
    boolean reversed;
    public Transaction(int number, int accountnum, int type, int amount) {
        this.number = number;
        this.accountnum = accountnum;
        this.type = type;
        this.amount = amount;
        this.reversed = false;
    }
    public void display() {
        System.out.println("Transaction number: " + number);
        System.out.println("Account number: " + accountnum);
        System.out.println("Type: " + (type == 1 ? "Deposit" : "Withdrawal"));
        System.out.println("Amount: " + amount);
        System.out.println("Reversed: " + reversed);
        System.out.println("--------------------");
    }
}
