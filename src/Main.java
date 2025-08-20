import com.hdfc.example.entities.*;
import com.hdfc.example.enums.TransactionType;
import com.hdfc.example.exceptions.InsufficientBalance;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    private static final Map<String, Customer> customers = new HashMap<>();
    private static final Map<String, Account> accounts = new HashMap<>();
    private static final List<Transaction> transactions = new ArrayList<>();

    private static final Scanner sc = new Scanner(System.in);
    private static final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss ");

    public static void main(String[] args) {
        System.out.println("=== HDFC Mini Bank - Java Training Project ===");
        System.out.println("Welcome to the HDFC Banking Application!");
        try {
            while (true) {
                showMainMenu();
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }

    private static void showMainMenu() {
        System.out.println("\n == Main Menu == ");
        System.out.println("1. Register New Customer");
        System.out.println("2. Create Account");
        System.out.println("3. Perform Transactions");
        System.out.println("4. View Account Details");
        System.out.println("5. View Transaction History");
        System.out.println("6. Simulate Concurrent Transfers");
        System.out.println("7. Demo Mode (Complete Flow)");
        System.out.println("8. Exit");

        System.out.print("Enter choice: ");
        int choice = getInput();
        switch (choice) {
            case 1:
                registerCustomer();
                break;
            case 2:
                createAccount();
                break;
            case 3:
                performTransaction();
                break;
            case 4:
                viewAccountDetails();
                break;
            case 5:
                viewtransactionhistory();
                break;
            case 6:
                simulateConcurrentTransfers();
                break;
            case 7:
                demoMode();
                break;
            case 8:
                System.out.println("Exiting... Goodbye!");
                return;
            default:
                System.out.println("Invalid choice! try again");

        }
    }

    private static int getInput() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please Enter a valid number");
            }
        }
    }

    public static void registerCustomer() {
        System.out.println("\n == Customer Registration == ");
        System.out.println(" Enter Customer ID: ");
        String customerId = sc.nextLine().trim();

        if (customers.containsKey(customerId)) {
            System.out.println("Customer already exists");
            return;
        }
        System.out.println("Enter name: ");
        String name = sc.nextLine().trim();

        System.out.println("Enter Email: ");
        String email = sc.nextLine().trim();

        System.out.println("Enter mobile no: ");
        String phone = sc.nextLine().trim();

        System.out.println("Enter dob in yyyy-mm-dd ");
        String dobStr = sc.nextLine().trim();
        LocalDate dateofBirth;
        try {
            dateofBirth = LocalDate.parse(dobStr, dateFormatter);
        } catch (Exception e) {
            System.out.println("Invalid date format ");
            return;
        }
        System.out.println("Enter the password: ");
        String password = sc.nextLine().trim();

        Customer customer = new Customer(customerId, name, phone, email, password, dateofBirth);
        System.out.println("Customer Registered Successfully!");
    }

    private static void createAccount() {
        System.out.println("\n==== Creating new Account====");

        System.out.println("Please enter customer Id");
        String customerId = sc.nextLine().trim();

        Customer customer = customers.get(customerId);
        if (customer == null) {
            System.out.println(" Customer not found! ");
            return;
        }
        System.out.println("Choose Account Type");
        System.out.println("1. Savings Account(6% interest and min balance of 1000");
        System.out.println("2. Current Account(4 % interest and no min balance)");
        System.out.println("Select the acc type: ");

        int typeChoice = getInput();
        Account account = null;

        System.out.println("Enter initial balance: ");
        String balance = sc.nextLine().trim();

        try {
            BigDecimal initialBalance = new BigDecimal(balance);
            String accountNo = generateAccountNo();

            switch (typeChoice) {
                case 1:
                    account = new SavingsAccount(accountNo, customerId, initialBalance);
                    break;
                case 2:
                    account = new CurrentAccount(accountNo, customerId, initialBalance);
                    break;
                default:
                    System.out.println("Invalid account type");
                    return;
            }
            accounts.put(accountNo, account);
            System.out.println("Congratulations, account created successfully " + accountNo);
        } catch (NumberFormatException e) {
            System.out.println("Invalid balance amount");
        }
    }

    private static String generateAccountNo() {
        return String.format("%10d", System.currentTimeMillis() % 10000000000L);
    }

    private static void performTransaction() {
        System.out.println("\n === Perform Transaction ===");
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");

        System.out.println("Please select the transaction type: ");

        int transactionChoice = getInput();

        switch (transactionChoice) {
            case 1:
                performDeposit();
                break;
            case 2:
                performWithdraw();
                break;
            case 3:
                performTransfer();
                break;
            default:
                System.out.println("Invalid Transaction Type");
        }

    }

    private static void performDeposit() {
        System.out.println("Enter account number: ");
        String accountNo = sc.nextLine().trim();
        Account account = accounts.get(accountNo);

        System.out.println(" Enter the deposit amount: ");
        String amountStr = sc.nextLine().trim();
        try {
            BigDecimal amount = new BigDecimal(amountStr);
            account.deposit(amount);

            String transactionId = generateTransactionId();
            Transaction transaction = new Transaction(transactionId, accountNo, TransactionType.DEPOSIT, amount, LocalDateTime.now());
            transactions.add(transaction);
        } catch (Exception e) {
            System.out.println("Hello");

        }
    }

    private static String generateTransactionId() {
        return "HDFC_TXN" + System.currentTimeMillis();
    }

    private static void performWithdraw() {
        System.out.println("Enter account number: ");
        String accountNo = sc.nextLine().trim();

        Account account = accounts.get(accountNo);

        if (account == null) {
            System.out.println("Account not registered! ");
            return;
        }
        System.out.println("Enter the withdraw amount: ");
        String amountStr = sc.nextLine().trim();

        try {
            BigDecimal amount = new BigDecimal(amountStr);
            account.withdraw(amount);
            String transactionId = generateTransactionId();
            Transaction transaction = new Transaction(transactionId, accountNo, TransactionType.WITHDRAW, amount, LocalDateTime.now());
            transactions.add(transaction);

            System.out.println("Withdrawal successful! Balance: " + account.getBalance());
        } catch (NumberFormatException e) {
            System.out.println("Invalid Amount! ");
        } catch (InsufficientBalance e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void performTransfer() {
        System.out.println("Enter source account no: ");
        String fromAccountNo = sc.nextLine().trim();

        Account fromAccount = accounts.get(fromAccountNo);
        if (fromAccount == null) {
            System.out.println("Source account not found! ");
            return;
        }

        System.out.println("Enter destination account no: ");
        String toAccountNo = sc.nextLine().trim();

        Account toAccount = accounts.get(toAccountNo);
        if (toAccount == null) {
            System.out.println("Destination account not found! ");
            return;
        }
        if (fromAccountNo.equals(toAccountNo)) {
            System.out.println("Can't transfer to same account! ");
        }
        System.out.println("Enter amount: ");
        String amountStr = sc.nextLine().trim();

        try {
            BigDecimal amount = new BigDecimal(amountStr);
            fromAccount.withdraw(amount);
            toAccount.deposit(amount);

            String transactionId = generateTransactionId();
            Transaction transaction = new Transaction(transactionId,amount, fromAccountNo, LocalDateTime.now(),TransactionType.TRANSFER,  toAccountNo);
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount entered!");
        } catch (InsufficientBalance e) {
            System.out.println("Error " + e.getMessage());
        }
    }

    private static void viewAccountDetails() {
        System.out.println("\n === Account Details ===");
        System.out.println("Enter the account number: ");
        String accountNo = sc.nextLine().trim();

        Account account = accounts.get(accountNo);
        if (account == null) {
            System.out.println("Account not found!");
            return;
        }
        System.out.println(account.toString());
        if (account instanceof SavingsAccount) {
            System.out.println("Account type: Savings Account!");
        } else {
            System.out.println("Account type: Current Account!");
        }
    }

    private static void viewtransactionhistory() {
        System.out.println("\n === Transaction History ===");
        System.out.println("Enter the account id: ");
        String accountNo = sc.nextLine().trim();

        Account account = accounts.get(accountNo);
        if (account == null) {
            System.out.println("Account not found!");
            return;
        }
        List<Transaction> accountTransactions = transactions.stream()
                .filter(t -> t.getAccountNo().equals(accountNo))
                .sorted(Comparator.comparing(Transaction::getTimestamp).reversed())
                .toList();
        if (accountTransactions.isEmpty()) {
            System.out.println("No transactions found!");
        }
        for (Transaction transaction : accountTransactions) {
            System.out.println(transaction.toString());
        }
        Map<TransactionType, Long> transactionSummary = accountTransactions.stream()
                .collect(Collectors.groupingBy(Transaction::getType, Collectors.counting()));

        System.out.println("\n === Transaction Summary ===");
        transactionSummary.forEach((type, count) ->
                System.out.println(type.getDisplayName() + " : " + count + " transactions "));



    }

}