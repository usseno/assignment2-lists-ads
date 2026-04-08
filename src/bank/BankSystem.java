package bank;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class BankSystem {

    // Part 1: Logical data structures
    static LinkedList<BankAccount> accounts = new LinkedList<>();
    static Stack<String> transactionHistory = new Stack<>();
    static Queue<String> billQueue = new LinkedList<>();
    static Queue<AccountRequest> accountRequests = new LinkedList<>();

    // Part 2: Physical data structure
    static BankAccount[] predefinedAccounts = new BankAccount[3];

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initializePredefinedAccounts();
        loadPredefinedAccountsIntoLinkedList();
        mainMenu();
    }

    // =========================
    // INITIALIZATION
    // =========================
    public static void initializePredefinedAccounts() {
        predefinedAccounts[0] = new BankAccount("A001", "Ali", 150000);
        predefinedAccounts[1] = new BankAccount("A002", "Sara", 220000);
        predefinedAccounts[2] = new BankAccount("A003", "John", 180000);
    }

    public static void loadPredefinedAccountsIntoLinkedList() {
        for (BankAccount account : predefinedAccounts) {
            accounts.add(account);
        }
    }

    // =========================
    // MAIN MENU
    // =========================
    public static void mainMenu() {
        while (true) {
            System.out.println("\n========== MINI BANKING MENU ==========");
            System.out.println("1 - Enter Bank");
            System.out.println("2 - Enter ATM");
            System.out.println("3 - Admin Area");
            System.out.println("4 - Show Physical Array Accounts");
            System.out.println("5 - Exit");
            System.out.print("Choose option: ");

            int choice = readInt();

            switch (choice) {
                case 1:
                    bankMenu();
                    break;
                case 2:
                    atmMenu();
                    break;
                case 3:
                    adminMenu();
                    break;
                case 4:
                    showPhysicalArrayAccounts();
                    break;
                case 5:
                    System.out.println("Program closed.");
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    // =========================
    // BANK MENU
    // =========================
    public static void bankMenu() {
        while (true) {
            System.out.println("\n------------- BANK MENU -------------");
            System.out.println("1 - Add new account");
            System.out.println("2 - Display all accounts");
            System.out.println("3 - Search account by username");
            System.out.println("4 - Deposit money");
            System.out.println("5 - Withdraw money");
            System.out.println("6 - Submit account opening request");
            System.out.println("7 - Add bill payment request");
            System.out.println("8 - Add transaction to history");
            System.out.println("9 - Undo last transaction");
            System.out.println("10 - Display last transaction");
            System.out.println("11 - Display full transaction history");
            System.out.println("12 - Back");
            System.out.print("Choose option: ");

            int choice = readInt();

            switch (choice) {
                case 1:
                    addNewAccount();
                    break;
                case 2:
                    displayAllAccounts();
                    break;
                case 3:
                    searchAccountByUsername();
                    break;
                case 4:
                    depositMoney();
                    break;
                case 5:
                    withdrawMoney();
                    break;
                case 6:
                    submitAccountOpeningRequest();break;
                case 7:
                    addBillPaymentRequest();
                    break;
                case 8:
                    addManualTransaction();
                    break;
                case 9:
                    undoLastTransaction();
                    break;
                case 10:
                    displayLastTransaction();
                    break;
                case 11:
                    displayTransactionHistory();
                    break;
                case 12:
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    // =========================
    // ATM MENU
    // =========================
    public static void atmMenu() {
        while (true) {
            System.out.println("\n------------- ATM MENU -------------");
            System.out.println("1 - Balance enquiry");
            System.out.println("2 - Withdraw");
            System.out.println("3 - Back");
            System.out.print("Choose option: ");

            int choice = readInt();

            switch (choice) {
                case 1:
                    balanceEnquiry();
                    break;
                case 2:
                    withdrawMoney();
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    // =========================
    // ADMIN MENU
    // =========================
    public static void adminMenu() {
        while (true) {
            System.out.println("\n------------- ADMIN MENU -------------");
            System.out.println("1 - View pending account requests");
            System.out.println("2 - Process next account request");
            System.out.println("3 - View bill payment queue");
            System.out.println("4 - Process next bill payment");
            System.out.println("5 - Back");
            System.out.print("Choose option: ");

            int choice = readInt();

            switch (choice) {
                case 1:
                    viewPendingAccountRequests();
                    break;
                case 2:
                    processNextAccountRequest();
                    break;
                case 3:
                    displayBillQueue();
                    break;
                case 4:
                    processNextBillPayment();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    // =========================
    // TASK 1: LINKEDLIST ACCOUNTS
    // =========================
    public static void addNewAccount() {
        System.out.print("Enter account number: ");
        String accountNumber = scanner.next();

        System.out.print("Enter username: ");
        String username = scanner.next();

        System.out.print("Enter balance: ");
        double balance = readDouble();

        accounts.add(new BankAccount(accountNumber, username, balance));
        System.out.println("Account added successfully.");
    }

    public static void displayAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
            return;
        }

        System.out.println("Accounts List:");
        int index = 1;
        for (BankAccount account : accounts) {
            System.out.println(index + ". " + account.getUsername() +
                    " - Balance: " + account.getBalance());
            index++;
        }
    }

    public static void searchAccountByUsername() {
        System.out.print("Enter username: ");
        String username = scanner.next();

        BankAccount account = findAccountByUsername(username);

        if (account == null) {
            System.out.println("Account not found.");
        } else {
            System.out.println("Found account: " + account);
        }
    }// =========================
    // TASK 2: DEPOSIT / WITHDRAW
    // =========================
    public static void depositMoney() {
        System.out.print("Enter username: ");
        String username = scanner.next();

        BankAccount account = findAccountByUsername(username);

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        System.out.print("Deposit amount: ");
        double amount = readDouble();

        if (amount <= 0) {
            System.out.println("Amount must be positive.");
            return;
        }

        account.deposit(amount);
        transactionHistory.push("Deposit " + amount + " to " + username);
        System.out.println("New balance: " + account.getBalance());
    }

    public static void withdrawMoney() {
        System.out.print("Enter username: ");
        String username = scanner.next();

        BankAccount account = findAccountByUsername(username);

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        System.out.print("Withdraw amount: ");
        double amount = readDouble();

        if (amount <= 0) {
            System.out.println("Amount must be positive.");
            return;
        }

        boolean success = account.withdraw(amount);

        if (!success) {
            System.out.println("Insufficient balance.");
            return;
        }

        transactionHistory.push("Withdraw " + amount + " from " + username);
        System.out.println("New balance: " + account.getBalance());
    }

    // =========================
    // TASK 3: STACK - TRANSACTION HISTORY
    // =========================
    public static void addManualTransaction() {
        scanner.nextLine();
        System.out.print("Enter transaction text: ");
        String text = scanner.nextLine();

        transactionHistory.push(text);
        System.out.println("Transaction added to stack.");
    }

    public static void undoLastTransaction() {
        if (transactionHistory.isEmpty()) {
            System.out.println("No transaction to undo.");
            return;
        }

        String removed = transactionHistory.pop();
        System.out.println("Undo -> " + removed + " removed");
    }

    public static void displayLastTransaction() {
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions in history.");
            return;
        }

        System.out.println("Last transaction: " + transactionHistory.peek());
    }

    public static void displayTransactionHistory() {
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions in history.");
            return;
        }

        System.out.println("Transaction History:");
        for (String item : transactionHistory) {
            System.out.println(item);
        }
    }

    // =========================
    // TASK 4: QUEUE - BILL PAYMENTS
    // =========================
    public static void addBillPaymentRequest() {
        scanner.nextLine();
        System.out.print("Enter bill payment request: ");
        String bill = scanner.nextLine();

        billQueue.offer(bill);
        System.out.println("Added: " + bill);
    }

    public static void displayBillQueue() {
        if (billQueue.isEmpty()) {
            System.out.println("Bill queue is empty.");
            return;
        }

        System.out.println("Bill Payment Queue:");
        for (String bill : billQueue) {
            System.out.println(bill);
        }
    }

    public static void processNextBillPayment() {
        if (billQueue.isEmpty()) {
            System.out.println("No bill payment requests.");
            return;
        }

        String processed = billQueue.poll();
        System.out.println("Processing: " + processed);

        if (billQueue.isEmpty()) {
            System.out.println("No remaining bills.");
        } else {
            System.out.println("Remaining queue:");
            for (String bill : billQueue) {System.out.println(bill);
            }
        }
    }

    // =========================
    // TASK 5: ACCOUNT OPENING QUEUE
    // =========================
    public static void submitAccountOpeningRequest() {
        System.out.print("Enter requested account number: ");
        String accountNumber = scanner.next();

        System.out.print("Enter username: ");
        String username = scanner.next();

        System.out.print("Enter initial balance: ");
        double balance = readDouble();

        accountRequests.offer(new AccountRequest(accountNumber, username, balance));
        System.out.println("Account request added to queue.");
    }

    public static void viewPendingAccountRequests() {
        if (accountRequests.isEmpty()) {
            System.out.println("No pending account requests.");
            return;
        }

        System.out.println("Pending Requests:");
        for (AccountRequest request : accountRequests) {
            System.out.println(request);
        }
    }

    public static void processNextAccountRequest() {
        if (accountRequests.isEmpty()) {
            System.out.println("No requests to process.");
            return;
        }

        AccountRequest request = accountRequests.poll();

        BankAccount newAccount = new BankAccount(
                request.getAccountNumber(),
                request.getUsername(),
                request.getInitialBalance()
        );

        accounts.add(newAccount);
        System.out.println("Processed and moved to LinkedList: " + newAccount);
    }

    // =========================
    // TASK 6: ARRAY (PHYSICAL STRUCTURE)
    // =========================
    public static void showPhysicalArrayAccounts() {
        System.out.println("\nPredefined accounts stored in array:");
        for (int i = 0; i < predefinedAccounts.length; i++) {
            System.out.println((i + 1) + ". " + predefinedAccounts[i]);
        }
    }

    // =========================
    // HELPERS
    // =========================
    public static BankAccount findAccountByUsername(String username) {
        for (BankAccount account : accounts) {
            if (account.getUsername().equalsIgnoreCase(username)) {
                return account;
            }
        }
        return null;
    }

    public static void balanceEnquiry() {
        System.out.print("Enter username: ");
        String username = scanner.next();

        BankAccount account = findAccountByUsername(username);

        if (account == null) {
            System.out.println("Account not found.");
        } else {
            System.out.println("Balance: " + account.getBalance());
        }
    }

    public static int readInt() {
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Enter an integer.");
            scanner.next();
        }
        return scanner.nextInt();
    }

    public static double readDouble() {
        while (!scanner.hasNextDouble()) {
            System.out.println("Invalid input. Enter a number.");
            scanner.next();
        }
        return scanner.nextDouble();
    }
}