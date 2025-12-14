package models;

import java.time.LocalDateTime;

public class FilmCategory extends Entity {

    private int filmId;
    private int categoryId;
    private LocalDateTime lastUpdate;

    public FilmCategory() {
        super();
    }

    public FilmCategory(int id, int filmId, int categoryId, LocalDateTime lastUpdate) {
        super(id);
        this.filmId = filmId;
        this.categoryId = categoryId;
        this.lastUpdate = lastUpdate;
    }

    // Getters y Setters

    public int getFilmId() {
        return filmId;
    }

    public void setFilmId(int filmId) {
        this.filmId = filmId;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public LocalDateTime getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(LocalDateTime lastUpdate) {
        this.lastUpdate = lastUpdate;
    }
}
