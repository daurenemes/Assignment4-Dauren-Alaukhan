package model;

public class Account extends BaseEntity {

    private String firstName;
    private String lastName;
    private int balance;

    public Account(int id, String firstName, String lastName, int balance) {
        super(id);
        this.firstName = firstName;
        this.lastName = lastName;
        this.balance = balance;
    }

    @Override
    public String getType() {
        return "ACCOUNT";
    }
}
