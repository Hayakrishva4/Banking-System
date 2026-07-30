package com.example;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Scanner;
import org.mindrot.jbcrypt.BCrypt;
class Account {
    int id;
    String hashedPin;
    BigDecimal balance;

    public Account(int id, String hashedPin, BigDecimal balance) {
        this.id = id;
        this.hashedPin = hashedPin;
        this.balance = balance;
    }
}
public class App {
    private static final ArrayList<Account> accounts = new ArrayList<>();

    // O(n) manual linear scan lookup
    private static Account findById(int id) {
        for (int i = 0; i < accounts.size(); i++) {
            if (accounts.get(i).id == id)
                return accounts.get(i);
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Create  2.Deposit  3.Withdraw  4.Balance  5.Exit");
            System.out.print("> ");
            int opt = scanner.nextInt();
            if (opt == 5)
                break;

            System.out.print("Account ID: ");
            int id = scanner.nextInt();
            Account acc = findById(id);

            switch (opt) {
                case 1 -> {
                    if (acc != null) {
                        System.out.println("Error: Duplicate ID");
                        break;
                    }
                    System.out.print("PIN: ");
                    String rawPin = scanner.next();
                    System.out.print("Deposit: ");
                    BigDecimal bal = scanner.nextBigDecimal();

                    // Hash PIN with BCrypt before object creation
                    String hashedPin = BCrypt.hashpw(rawPin, BCrypt.gensalt());
                    accounts.add(new Account(id, hashedPin, bal));
                    System.out.println("Account created.");
                }
                case 2 -> {
                    if (acc == null) {
                        System.out.println("Error: Not found");
                        break;
                    }
                    System.out.print("Amount: ");
                    BigDecimal amt = scanner.nextBigDecimal();
                    if (amt.compareTo(BigDecimal.ZERO) > 0) {
                        acc.balance = acc.balance.add(amt);
                        System.out.println("Deposited.");
                    }
                }
                case 3 -> {
                    if (acc == null) {
                        System.out.println("Error: Not found");
                        break;
                    }
                    System.out.print("PIN: ");
                    String pin = scanner.next();
                    System.out.print("Amount: ");
                    BigDecimal amt = scanner.nextBigDecimal();

                    // Verify PIN strictly via BCrypt.checkpw()
                    if (!BCrypt.checkpw(pin, acc.hashedPin)) {
                        System.out.println("Error: Invalid PIN");
                    } else if (amt.compareTo(BigDecimal.ZERO) <= 0 || amt.compareTo(acc.balance) > 0) {
                        System.out.println("Error: Refused (Insufficient funds / Invalid amount)");
                    } else {
                        acc.balance = acc.balance.subtract(amt);
                        System.out.println("Withdrawn.");
                    }
                }
                case 4 -> System.out.println(acc != null ? "Balance: ₹" + acc.balance : "Error: Not found");
            }
        }
        scanner.close();
    }
}