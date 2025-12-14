package dao;

import config.Conexion;
import models.FilmActor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FilmActorDao {

    // INSERTAR
    public boolean insert(FilmActor fa) {
        String sql = "INSERT INTO film_actor (actor_id, film_id) VALUES (?, ?)";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, fa.getActorId());
            ps.setInt(2, fa.getFilmId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // OBTENER POR FILM Y ACTOR
    public FilmActor getByIds(int actorId, int filmId) {
        String sql = "SELECT * FROM film_actor WHERE actor_id=? AND film_id=?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, actorId);
            ps.setInt(2, filmId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearFilmActor(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // LISTAR TODOS
    public List<FilmActor> getAll() {
        List<FilmActor> lista = new ArrayList<>();
        String sql = "SELECT * FROM film_actor";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearFilmActor(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // ACTUALIZAR (solo last_update)
    public boolean update(FilmActor fa) {
        String sql = "UPDATE film_actor SET last_update=? WHERE actor_id=? AND film_id=?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setTimestamp(1, Timestamp.valueOf(fa.getLastUpdate()));
            ps.setInt(2, fa.getActorId());
            ps.setInt(3, fa.getFilmId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ELIMINAR
    public boolean delete(int actorId, int filmId) {
        String sql = "DELETE FROM film_actor WHERE actor_id=? AND film_id=?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, actorId);
            ps.setInt(2, filmId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // MAPEAR RESULTSET A OBJETO FilmActor
    private FilmActor mapearFilmActor(ResultSet rs) throws SQLException {
        FilmActor fa = new FilmActor();
        fa.setActorId(rs.getInt("actor_id"));
        fa.setFilmId(rs.getInt("film_id"));

        Timestamp ts = rs.getTimestamp("last_update");
        if (ts != null) {
            fa.setLastUpdate(ts.toLocalDateTime());
        } else {
            fa.setLastUpdate(null);
        }

        return fa;
    }
}
