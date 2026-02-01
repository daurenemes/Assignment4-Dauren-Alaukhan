package model;

public class FreeComputer extends Computer {

    public FreeComputer(int id) {
        super(id);
    }

    @Override
    public String getType() {
        return "FREE";
    }
}
