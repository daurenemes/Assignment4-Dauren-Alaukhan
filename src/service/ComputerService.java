package service;

import repository.ComputerRepository;

import java.sql.ResultSet;
import java.util.Scanner;

public class ComputerService {

    private final ComputerRepository repo = new ComputerRepository();
    private final Scanner sc = new Scanner(System.in);

    public void printSeats() {
        try {
            ResultSet free = repo.getFree();
            System.out.println("Free computers:");
            while (free.next()) {
                System.out.println("Computer " + free.getInt(1));
            }

            ResultSet taken = repo.getTaken();
            System.out.println("Taken computers:");
            while (taken.next()) {
                System.out.println("Computer " + taken.getInt(1) +
                        " | Account " + taken.getInt(2));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void takeSeat() {
        try {
            System.out.print("Computer ID: ");
            int c = sc.nextInt();
            System.out.print("Account ID: ");
            int a = sc.nextInt();
            repo.take(c, a);
            System.out.println("Computer taken");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void freeSeat() {
        try {
            System.out.print("Computer ID: ");
            repo.free(sc.nextInt());
            System.out.println("Computer freed");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
