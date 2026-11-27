package bankbranchds;
public class TellerRequest {
    int accountNo;
    int type;
    int amount;
    public TellerRequest(int accountNo, int type, int amount) {
        this.accountNo = accountNo;
        this.type = type;
        this.amount = amount;
    }
    public String toString() {
        return "Account " + accountNo + " | " + (type == 1 ? "Deposit" : "Withdrawal") + " | Amount " + amount;
    }
}
