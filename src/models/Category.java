package models;

import java.time.LocalDateTime;

public class Category extends Entity {

    private String name;
    private LocalDateTime lastUpdate;

    public Category() {
        super();
    }

    public Category(int id, String name, LocalDateTime lastUpdate) {
        super(id);
        this.name = name;
        this.lastUpdate = lastUpdate;
    }

    // Getters y Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDateTime getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(LocalDateTime lastUpdate) {
        this.lastUpdate = lastUpdate;
    }
}
