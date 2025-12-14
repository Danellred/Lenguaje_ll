package dao;

import config.Conexion;
import models.FilmText;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FilmTextDao {

    // INSERTAR
    public boolean insert(FilmText ft) {
        String sql = "INSERT INTO film_text (film_id, title, description) VALUES (?, ?, ?)";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, ft.getFilmId());
            ps.setString(2, ft.getTitle());
            ps.setString(3, ft.getDescription());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // OBTENER POR ID
    public FilmText getById(int filmId) {
        String sql = "SELECT * FROM film_text WHERE film_id=?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, filmId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearFilmText(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // LISTAR TODOS
    public List<FilmText> getAll() {
        List<FilmText> lista = new ArrayList<>();
        String sql = "SELECT * FROM film_text";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearFilmText(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // ACTUALIZAR
    public boolean update(FilmText ft) {
        String sql = "UPDATE film_text SET title=?, description=?, last_update=? WHERE film_id=?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, ft.getTitle());
            ps.setString(2, ft.getDescription());
            ps.setTimestamp(3, Timestamp.valueOf(ft.getLastUpdate()));
            ps.setInt(4, ft.getFilmId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ELIMINAR
    public boolean delete(int filmId) {
        String sql = "DELETE FROM film_text WHERE film_id=?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, filmId);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // MAPEAR RESULTSET A OBJETO FilmText
    private FilmText mapearFilmText(ResultSet rs) throws SQLException {
        FilmText ft = new FilmText();
        ft.setFilmId(rs.getInt("film_id"));
        ft.setTitle(rs.getString("title"));
        ft.setDescription(rs.getString("description"));

        Timestamp ts = rs.getTimestamp("last_update");
        if (ts != null) {
            ft.setLastUpdate(ts.toLocalDateTime());
        } else {
            ft.setLastUpdate(null);
        }

        return ft;
    }
}
