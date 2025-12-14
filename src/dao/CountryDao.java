package dao;

import config.Conexion;
import models.Country;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CountryDao {

    // INSERTAR
    public boolean insert(Country country) {
        String sql = "INSERT INTO country (country) VALUES (?)";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, country.getCountry());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // OBTENER POR ID
    public Country getById(int id) {
        String sql = "SELECT * FROM country WHERE country_id = ?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearCountry(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // LISTAR TODOS
    public List<Country> getAll() {
        List<Country> lista = new ArrayList<>();
        String sql = "SELECT * FROM country";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearCountry(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // ACTUALIZAR
    public boolean update(Country country) {
        String sql = "UPDATE country SET country=? WHERE country_id=?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, country.getCountry());
            ps.setInt(2, country.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ELIMINAR
    public boolean delete(int id) {
        String sql = "DELETE FROM country WHERE country_id=?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // MAPEAR RESULTSET → OBJETO Country
    private Country mapearCountry(ResultSet rs) throws SQLException {
        Country c = new Country();

        c.setId(rs.getInt("country_id"));
        c.setCountry(rs.getString("country"));

        return c;
    }
}
