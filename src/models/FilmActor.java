package models;

import java.time.LocalDateTime;

public class FilmActor extends Entity {

    private int actorId;
    private int filmId;
    private LocalDateTime lastUpdate;

    public FilmActor() {
        super();
    }

    public FilmActor(int id, int actorId, int filmId, LocalDateTime lastUpdate) {
        super(id);
        this.actorId = actorId;
        this.filmId = filmId;
        this.lastUpdate = lastUpdate;
    }

    // Getters y Setters

    public int getActorId() {
        return actorId;
    }

    public void setActorId(int actorId) {
        this.actorId = actorId;
    }

    public int getFilmId() {
        return filmId;
    }

    public void setFilmId(int filmId) {
        this.filmId = filmId;
    }

    public LocalDateTime getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(LocalDateTime lastUpdate) {
        this.lastUpdate = lastUpdate;
    }
}
