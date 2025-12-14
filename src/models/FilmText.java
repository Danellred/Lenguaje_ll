package models;

import java.time.LocalDateTime;

public class FilmText extends Entity {

    private int filmId;
    private String title;
    private String description;
    private LocalDateTime lastUpdate;

    public FilmText() { super(); }

    public FilmText(int id, int filmId, String title, String description, LocalDateTime lastUpdate) {
        super(id);
        this.filmId = filmId;
        this.title = title;
        this.description = description;
        this.lastUpdate = lastUpdate;
    }

    public int getFilmId() { return filmId; }
    public void setFilmId(int filmId) { this.filmId = filmId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDateTime getLastUpdate() { return lastUpdate; }
    public void setLastUpdate(LocalDateTime lastUpdate) { this.lastUpdate = lastUpdate; }
}
