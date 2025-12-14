package models;

public abstract class Entity {
    protected int id;
    protected boolean active = true;

     public Entity() {
        // constructor vacío
    }

    public Entity(int id) {
        this.id = id;
        this.active = true;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    
}
