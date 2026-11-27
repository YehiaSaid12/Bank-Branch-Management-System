package bankbranchds;

import java.util.Scanner;

public class Main {
// ...
    static AccountList accounts = new AccountList();
    static TellerQueue line = new TellerQueue();
    static UndoStack undo = new UndoStack();
    static TransactionLog log = new TransactionLog();

    static int nextTransaction = 1001;
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        run();
    }

    static int readInt(String message) {
        while (true) {
            System.out.print(message);
            String text = input.nextLine().trim();

            try {
                return Integer.parseInt(text);
            } catch (NumberFormatException ex) {
                System.out.println("Enter a valid whole number.");
            }
        }
    }

    static int positiveAmount() {
        while (true) {
            int amount = readInt("Amount: ");
            if (amount > 0)
                return amount;

            System.out.println("Amount must be positive.");
        }
    }

    static void pause() {
        System.out.println("Press Enter to continue.");
        input.nextLine();
    }

    static boolean continueOperation() {
        while (true) {
            int choice = readInt("1. Continue  0. Back: ");

            if (choice == 1)
                return true;
            if (choice == 0)
                return false;

            System.out.println("Invalid option.");
        }
    }

    static void run() {
        while (true) {
            System.out.println("\n=== BANK BRANCH ===");
            System.out.println("1. Admin menu");
            System.out.println("2. Customer menu");
            System.out.println("3. Exit");

            switch (readInt("Choose: ")) {
                case 1: adminMenu(); break;
                case 2: customerMenu(); break;
                case 3:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option.");
                    pause();
            }
        }
    }

    static void adminMenu() {
        while (true) {
            System.out.println("\n=== ADMIN ===");
            System.out.println("1. Open account");
            System.out.println("2. Close account");
            System.out.println("3. View accounts");
            System.out.println("4. Serve next customer");
            System.out.println("5. Undo last transaction");
            System.out.println("6. Dashboard");
            System.out.println("7. Back");
            System.out.println("8. Waiting line");
            System.out.println("9. Transaction log");
            System.out.println("10. Undo history");
            System.out.println("11. Find transaction");

            switch (readInt("Choose: ")) {
                case 1:
                    do {
                        openAccount();
                    } while (continueOperation());
                    continue;

                case 2:
                    do {
                        closeAccount();
                    } while (continueOperation());
                    continue;

                case 3: accounts.display(); break;
                case 4: serveNext(); break;
                case 5: undoLast(); break;
                case 6: dashboard(); break;
                case 7: return;
                case 8: line.display(); break;
                case 9: log.display(); break;
                case 10: undo.display(); break;
                case 11: searchMenu(); continue;
                default:
                    System.out.println("Invalid option.");
            }
            pause();
        }
    }

    static void customerMenu() {
        while (true) {
            System.out.println("\n=== CUSTOMER ===");
            System.out.println("1. Join waiting line");
            System.out.println("2. Check balance");
            System.out.println("3. Find transaction");
            System.out.println("4. Back");

            switch (readInt("Choose: ")) {
                case 1:
                    do {
                        joinLine();
                    } while (continueOperation());
                    continue;

                case 2: checkBalance(); break;
                case 3: searchMenu(); continue;
                case 4: return;
                default:
                    System.out.println("Invalid option.");
            }
            pause();
        }
    }

    static void searchMenu() {
        while (true) {
            System.out.println("\n=== FIND TRANSACTION ===");
            System.out.println("1. Search by account number");
            System.out.println("2. Search by transaction number");
            System.out.println("0. Back");

            switch (readInt("Choose: ")) {
                case 1: viewTransactions(); break;
                case 2: findTransaction(); break;
                case 0: return;
                default:
                    System.out.println("Invalid option.");
            }
            pause();
        }
    }

    static void openAccount() {
        System.out.print("Customer name: ");
        String name = input.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        Account account = accounts.open(name);
        System.out.println("Opened account " + account.number
                + " for " + account.name);
    }

    static void closeAccount() {
        int number = readInt("Account number to close: ");
        Account account = accounts.find(number);

        if (account == null)
            System.out.println("Account not found.");
        else if (account.balance != 0)
            System.out.println("Balance must be zero.");
        else if (line.contains(number))
            System.out.println("Account has a waiting request.");
        else if (undo.contains(number))
            System.out.println("Account has undo history.");
        else {
            accounts.remove(number);
            System.out.println("Account closed.");
        }
    }

    static void joinLine() {
        int number = readInt("Account number: ");

        if (accounts.find(number) == null) {
            System.out.println("Account not found.");
            return;
        }

        if (line.isFull()) {
            System.out.println("Waiting line is full. Come back later.");
            return;
        }

        int type = readInt("1. Deposit  2. Withdrawal: ");

        if (type != 1 && type != 2) {
            System.out.println("Invalid request type.");
            return;
        }

        int amount = positiveAmount();
        TellerRequest request = new TellerRequest(number, type, amount);

        line.enqueue(request);
        System.out.println("Request added to waiting line.");
        System.out.println("Your position: " + line.count());
    }

    static void serveNext() {
        if (line.isEmpty()) {
            System.out.println("Waiting line is empty.");
            return;
        }

        TellerRequest request = line.peek();
        Account account = accounts.find(request.accountNo);

        System.out.println("Serving: " + request);

        if (account == null) {
            line.dequeue();
            System.out.println("Invalid account.");
            return;
        }

        if (request.type == 2 && account.balance < request.amount) {
            line.dequeue();
            System.out.println("Insufficient funds.");
            return;
        }

        if (log.isFull()) {
            System.out.println("Transaction log is full.");
            return;
        }

        if (undo.isFull()) {
            System.out.println("Undo stack is full.");
            return;
        }

        if (request.type == 1)
            account.balance += request.amount;
        else
            account.balance -= request.amount;

        Transaction transaction = new Transaction(
                nextTransaction, request.accountNo,
                request.type, request.amount);

        log.add(transaction);
        undo.push(transaction);
        line.dequeue();
        nextTransaction++;

        System.out.println("Transaction completed successfully.");
        System.out.println("Transaction number: " + transaction.number);
        System.out.println("New balance: " + account.balance);
    }

    static void undoLast() {
        if (undo.isEmpty()) {
            System.out.println("Nothing to undo.");
            return;
        }

        Transaction transaction = undo.peek();
        Account account = accounts.find(transaction.accountnum);

        if (account == null) {
            System.out.println("Account no longer exists.");
            return;
        }

        if (transaction.type == 1) {
            if (account.balance < transaction.amount) {
                System.out.println("Cannot undo deposit: insufficient funds.");
                return;
            }
            account.balance -= transaction.amount;
        } else {
            account.balance += transaction.amount;
        }

        undo.pop();
        transaction.reversed = true;

        System.out.println("Transaction reversed successfully.");
        transaction.display();
        System.out.println("New balance: " + account.balance);
    }

    static void checkBalance() {
        int number = readInt("Account number: ");
        Account account = accounts.find(number);

        if (account == null)
            System.out.println("Account not found.");
        else
            account.display();
    }

    static void viewTransactions() {
        int number = readInt("Account number: ");
        log.displayByAccount(number);
    }

    static void findTransaction() {
        int number = readInt("Transaction number: ");
        int index = log.binarySearch(number);

        if (index == -1)
            System.out.println("Transaction not found.");
        else
            log.items[index].display();

        System.out.println("Binary search comparisons: "
                + log.getLastComparisons());
    }

    static void dashboard() {
        System.out.println("\n=== DASHBOARD ===");

        System.out.println("Accounts: " + accounts.count());
        System.out.println("Total bank balances: " + accounts.totalBalance());
        System.out.println("Waiting requests: " + line.count());

        if (line.isEmpty())
            System.out.println("Front account: None");
        else
            System.out.println("Front account: " + line.peek().accountNo);

        System.out.println("Available undo entries: " + undo.count());

        if (undo.isEmpty())
            System.out.println("Top transaction: None");
        else
            System.out.println("Top transaction: " + undo.peek().number);

        System.out.println("Completed transactions: " + log.count());
        System.out.println("Reversed transactions: " + log.reversedCount());
    }
}
