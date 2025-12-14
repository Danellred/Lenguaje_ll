package models;

import java.time.LocalDateTime;

public class Language extends Entity {

    private String name;
    private LocalDateTime lastUpdate;

    public Language() {
        super();
    }

    public Language(int id, String name, LocalDateTime lastUpdate) {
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
