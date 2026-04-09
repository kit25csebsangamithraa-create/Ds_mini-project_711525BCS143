import java.util.*;

class BankingSystem {

    static int arr[] = new int[100];
    static int n = 0;

    // Insert Data
    static void insertData(Scanner sc) {
        System.out.print("Enter number of transactions: ");
        n = sc.nextInt();

        System.out.println("Enter transaction amounts:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
    }

    // Display Data
    static void displayData() {
        if (n == 0) {
            System.out.println("No transactions available.");
            return;
        }

        System.out.println("Transactions:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // Deposit
    static void deposit(Scanner sc) {
        if (n >= arr.length) {
            System.out.println("Storage full!");
            return;
        }

        System.out.print("Enter deposit amount: ");
        int amount = sc.nextInt();
        arr[n++] = amount;

        System.out.println("Deposit successful.");
    }

    // Withdraw
    static void withdraw(Scanner sc) {
        if (n == 0) {
            System.out.println("No transactions available.");
            return;
        }

        System.out.print("Enter amount to withdraw: ");
        int amount = sc.nextInt();

        for (int i = 0; i < n; i++) {
            if (arr[i] == amount) {
                // delete element
                for (int j = i; j < n - 1; j++) {
                    arr[j] = arr[j + 1];
                }
                n--;
                System.out.println("Withdrawal successful.");
                return;
            }
        }

        System.out.println("Transaction not found.");
    }

    // Search
    static void search(Scanner sc) {
        if (n == 0) {
            System.out.println("No transactions available.");
            return;
        }

        System.out.print("Enter amount to search: ");
        int key = sc.nextInt();

        for (int i = 0; i < n; i++) {
            if (arr[i] == key) {
                System.out.println("Transaction found at position " + (i + 1));
                return;
            }
        }

        System.out.println("Transaction not found.");
    }

    // Main Method (IMPORTANT)
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Banking System Menu ---");
            System.out.println("1. Insert Transactions");
            System.out.println("2. Display Transactions");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Search Transaction");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    insertData(sc);
                    break;
                case 2:
                    displayData();
                    break;
                case 3:
                    deposit(sc);
                    break;
                case 4:
                    withdraw(sc);
                    break;
                case 5:
                    search(sc);
                    break;
                case 6:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}1