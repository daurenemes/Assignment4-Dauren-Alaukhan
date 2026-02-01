package model;

public class TakenComputer extends Computer {

    private int accountId;

    public TakenComputer(int id, int accountId) {
        super(id);
        this.accountId = accountId;
    }

    @Override
    public String getType() {
        return "TAKEN by account " + accountId;
    }
}
