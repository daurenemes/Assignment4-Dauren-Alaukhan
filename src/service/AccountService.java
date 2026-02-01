package service;

import repository.AccountRepository;

import java.sql.ResultSet;
import java.util.Scanner;

public class AccountService {

    private final AccountRepository repo = new AccountRepository();
    private final Scanner sc = new Scanner(System.in);

    public void checkAccount(int id) {
        try {
            ResultSet rs = repo.findById(id);
            if (rs.next()) {
                System.out.println("Name: " + rs.getString("first_name") + " " + rs.getString("last_name"));
                System.out.println("Balance: " + rs.getInt("balance"));
            } else {
                System.out.println("Invalid account");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void topUp() {
        try {
            System.out.print("Account ID: ");
            int id = sc.nextInt();
            System.out.print("Amount: ");
            int amount = sc.nextInt();
            repo.updateBalance(id, amount, true);
            System.out.println("Balance updated");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void removeBalance() {
        try {
            System.out.print("Account ID: ");
            int id = sc.nextInt();
            System.out.print("Amount: ");
            int amount = sc.nextInt();
            repo.updateBalance(id, amount, false);
            System.out.println("Balance updated");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addAccount() {
        try {
            System.out.print("ID: ");
            int id = sc.nextInt();
            System.out.print("First name: ");
            String fn = sc.next();
            System.out.print("Last name: ");
            String ln = sc.next();
            System.out.print("Password: ");
            String pass = sc.next();
            repo.insert(id, fn, ln, pass);
            System.out.println("Account added");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
