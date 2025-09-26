import java.util.Scanner;

public class SimpleBankingApp {

    static class BankAccount {
        int accNo;
        String holder;
        double balance;
        String mail;
        String phone;

        BankAccount(int num, String name, double amount, String email, String ph) {
            accNo = num;
            holder = name;
            balance = amount;
            mail = email;
            phone = ph;
        }

        void addMoney(double amt) {
            if (amt > 0) {
                balance += amt;
                System.out.println("Amount deposited. New Balance: $" + balance);
            } else {
                System.out.println("❌ Deposit must be positive!");
            }
        }

        void takeMoney(double amt) {
            if (amt <= 0) {
                System.out.println("❌ Withdrawal must be positive!");
            } else if (amt > balance) {
                System.out.println("❌ Not enough balance!");
            } else {
                balance -= amt;
                System.out.println("Money withdrawn. Remaining Balance: $" + balance);
            }
        }

        void showInfo() {
            System.out.println("\n=== Account Information ===");
            System.out.println("Account No: " + accNo);
            System.out.println("Name      : " + holder);
            System.out.println("Balance   : $" + balance);
            System.out.println("Email     : " + mail);
            System.out.println("Phone     : " + phone);
        }

        void changeContact(String newMail, String newPhone) {
            if (newMail.contains("@") && newMail.contains(".")) mail = newMail;
            if (newPhone.matches("\\d{10,}")) phone = newPhone;
            System.out.println("✔ Contact info updated!");
        }
    }

    static BankAccount[] bankList = new BankAccount[50];
    static int totalAccounts = 0;
    static int nextAccNo = 5001;
    static Scanner sc = new Scanner(System.in);

    static void openAccount() {
        if (totalAccounts >= bankList.length) {
            System.out.println("⚠ Cannot create more accounts!");
            return;
        }
        System.out.print("Enter Name: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }
        System.out.print("Enter Starting Balance: ");
        double startBal = getAmount();
        if (startBal < 0) return;
        System.out.print("Enter Email: ");
        String email = sc.nextLine().trim();
        System.out.print("Enter Phone: ");
        String ph = sc.nextLine().trim();
        bankList[totalAccounts] = new BankAccount(nextAccNo, name, startBal, email, ph);
        System.out.println("🎉 Account created with Account No: " + nextAccNo);
        totalAccounts++;
        nextAccNo++;
    }

    static void depositMoney() {
        BankAccount acc = findAccount();
        if (acc != null) {
            System.out.print("Enter amount to deposit: ");
            acc.addMoney(getAmount());
        }
    }

    static void withdrawMoney() {
        BankAccount acc = findAccount();
        if (acc != null) {
            System.out.print("Enter amount to withdraw: ");
            acc.takeMoney(getAmount());
        }
    }

    static void viewDetails() {
        BankAccount acc = findAccount();
        if (acc != null) acc.showInfo();
    }

    static void editContact() {
        BankAccount acc = findAccount();
        if (acc != null) {
            System.out.print("Enter new Email: ");
            String mail = sc.nextLine().trim();
            System.out.print("Enter new Phone: ");
            String ph = sc.nextLine().trim();
            acc.changeContact(mail, ph);
        }
    }

    static BankAccount findAccount() {
        if (totalAccounts == 0) {
            System.out.println("No accounts exist yet!");
            return null;
        }
        System.out.print("Enter Account No: ");
        try {
            int num = Integer.parseInt(sc.nextLine());
            for (int i = 0; i < totalAccounts; i++) {
                if (bankList[i].accNo == num) return bankList[i];
            }
            System.out.println("⚠ Account not found!");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number!");
        }
        return null;
    }

    static double getAmount() {
        try {
            double amt = Double.parseDouble(sc.nextLine());
            return amt;
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount!");
            return -1;
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Welcome to Simple Banking App ===");
        while (true) {
            System.out.println("\n1. Open Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. View Details");
            System.out.println("5. Edit Contact");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");
            String ch = sc.nextLine();
            switch (ch) {
                case "1": openAccount(); break;
                case "2": depositMoney(); break;
                case "3": withdrawMoney(); break;
                case "4": viewDetails(); break;
                case "5": editContact(); break;
                case "6":
                    System.out.println("Thanks for using the app!");
                    sc.close();
                    return;
                default:
                    System.out.println("⚠ Please enter a number 1–6.");
            }
        }
    }
}
