package controller;

import service.AccountService;
import service.ComputerService;

import java.util.Scanner;

public class MainController {

    private final AccountService accountService = new AccountService();
    private final ComputerService computerService = new ComputerService();

    public void run() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("""
                Art Gallery Management System

                1. List of computers
                2. Check account
                3. Top up balance
                4. Remove balance
                5. Take a seat
                6. Free up a seat
                7. Add an account

                Select: """);

            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> computerService.printSeats();
                case 2 -> {
                    System.out.print("Enter account number: ");
                    accountService.checkAccount(scanner.nextInt());
                }
                case 3 -> accountService.topUp();
                case 4 -> accountService.removeBalance();
                case 5 -> computerService.takeSeat();
                case 6 -> computerService.freeSeat();
                case 7 -> accountService.addAccount();
            }
        }
    }
}
