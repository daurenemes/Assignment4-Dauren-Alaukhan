package model;

public abstract class BaseEntity {
    private int id;

    protected BaseEntity(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public abstract String getType();
}
