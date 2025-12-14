package dao;

import config.Conexion;
import models.Language;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LanguageDao {

    // INSERTAR
    public boolean insert(Language language) {
        String sql = "INSERT INTO language (name) VALUES (?)";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, language.getName());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // OBTENER POR ID
    public Language getById(int id) {
        String sql = "SELECT * FROM language WHERE language_id=?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearLanguage(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // LISTAR TODOS
    public List<Language> getAll() {
        List<Language> lista = new ArrayList<>();
        String sql = "SELECT * FROM language";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearLanguage(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // ACTUALIZAR
    public boolean update(Language language) {
        String sql = "UPDATE language SET name=? WHERE language_id=?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, language.getName());
            ps.setInt(2, language.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ELIMINAR
    public boolean delete(int id) {
        String sql = "DELETE FROM language WHERE language_id=?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // MAPEAR RESULTSET A OBJETO Language
    private Language mapearLanguage(ResultSet rs) throws SQLException {
        Language lang = new Language();
        lang.setId(rs.getInt("language_id"));
        lang.setName(rs.getString("name"));

        Timestamp ts = rs.getTimestamp("last_update");
        if (ts != null) {
            lang.setLastUpdate(ts.toLocalDateTime());
        } else {
            lang.setLastUpdate(null);
        }

        return lang;
    }
}
