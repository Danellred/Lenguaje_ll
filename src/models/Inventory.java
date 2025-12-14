package models;

import java.time.LocalDateTime;

public class Inventory extends Entity {

    private Film film;
    private Store store;
    private LocalDateTime lastUpdate;

    public Inventory() {
        super();
    }

    public Inventory(int id, Film film, Store store, LocalDateTime lastUpdate) {
        super(id);
        this.film = film;
        this.store = store;
        this.lastUpdate = lastUpdate;
    }

    // Getters y Setters
    public Film getFilm() {
        return film;
    }

    public void setFilm(Film film) {
        this.film = film;
    }

    public Store getStore() {
        return store;
    }

    public void setStore(Store store) {
        this.store = store;
    }

    public LocalDateTime getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(LocalDateTime lastUpdate) {
        this.lastUpdate = lastUpdate;
    }
}
