package dao;

import config.Conexion;
import models.FilmCategory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FilmCategoryDao {

    // INSERTAR
    public boolean insert(FilmCategory fc) {
        String sql = "INSERT INTO film_category (film_id, category_id) VALUES (?, ?)";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, fc.getFilmId());
            ps.setInt(2, fc.getCategoryId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // OBTENER POR FILM Y CATEGORY
    public FilmCategory getByIds(int filmId, int categoryId) {
        String sql = "SELECT * FROM film_category WHERE film_id=? AND category_id=?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, filmId);
            ps.setInt(2, categoryId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearFilmCategory(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // LISTAR TODOS
    public List<FilmCategory> getAll() {
        List<FilmCategory> lista = new ArrayList<>();
        String sql = "SELECT * FROM film_category";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearFilmCategory(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // ACTUALIZAR (solo last_update)
    public boolean update(FilmCategory fc) {
        String sql = "UPDATE film_category SET last_update=? WHERE film_id=? AND category_id=?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setTimestamp(1, Timestamp.valueOf(fc.getLastUpdate()));
            ps.setInt(2, fc.getFilmId());
            ps.setInt(3, fc.getCategoryId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ELIMINAR
    public boolean delete(int filmId, int categoryId) {
        String sql = "DELETE FROM film_category WHERE film_id=? AND category_id=?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, filmId);
            ps.setInt(2, categoryId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // MAPEAR RESULTSET A OBJETO FilmCategory
    private FilmCategory mapearFilmCategory(ResultSet rs) throws SQLException {
        FilmCategory fc = new FilmCategory();
        fc.setFilmId(rs.getInt("film_id"));
        fc.setCategoryId(rs.getInt("category_id"));

        Timestamp ts = rs.getTimestamp("last_update");
        if (ts != null) {
            fc.setLastUpdate(ts.toLocalDateTime());
        } else {
            fc.setLastUpdate(null);
        }

        return fc;
    }
}
